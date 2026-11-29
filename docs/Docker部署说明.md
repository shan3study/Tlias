# Docker 部署说明

本文档说明 Tlias 系统使用 Docker Compose 部署到 Linux 服务器的完整流程。

---

## 一、部署架构

```
                 用户浏览器
                     │
                     ▼
        ┌────────────────────────┐
        │  tlias-nginx (80)      │  托管前端静态资源
        │  nginx:alpine          │  反向代理 /api → app:8080
        └───────────┬────────────┘
                    │ tlias-network（自定义桥接网络）
                    ▼
        ┌────────────────────────┐
        │  tlias-app (8080)      │  Spring Boot 后端
        │  自构建镜像             │
        └───────────┬────────────┘
                    │
                    ▼
        ┌────────────────────────┐
        │  tlias-mysql (3306)    │  MySQL 8.0
        │  mysql:8.0             │  数据卷持久化
        └────────────────────────┘
```

三个容器位于同一自定义网络 `tlias-network`，通过**服务名**互相访问：
- 后端连接数据库：`jdbc:mysql://mysql:3306/tlias`
- Nginx 转发后端：`http://app:8080`

---

## 二、文件清单

| 文件 | 用途 |
|------|------|
| `Dockerfile` | 构建后端应用镜像 |
| `docker-compose.yml` | 编排 MySQL、后端、Nginx 三个容器 |
| `nginx.conf` | Nginx 配置：静态资源 + 反向代理 |
| `.env.example` | 环境变量模板 |
| `sql/tlias.sql` | 数据库初始化脚本 |

---

## 三、部署前置条件

1. **服务器已安装 Docker 与 Docker Compose**

```bash
# 检查版本
docker -v
docker compose version
```

2. **已构建后端 jar 包**

```bash
# 在项目根目录执行
cd tlias-parent
mvn clean install -DskipTests

# 生成 tlias-web-projectment/target/tlias-web-projectment.jar
```

3. **已构建前端静态资源**

```bash
cd vue-tlias-management
npm install
npm run build
# 生成 dist 目录
```

---

## 四、部署步骤

### 1. 上传代码到服务器

```bash
# 方式一：Git 拉取
git clone https://github.com/shan3study/tlias-frontend.git
cd tlias-frontend

# 方式二：压缩包上传
scp -r web-ai-project3 root@服务器IP:/opt/
```

### 2. 配置环境变量

```bash
cp .env.example .env
vim .env   # 修改 MySQL 密码等配置
```

### 3. 初始化数据库

将建表脚本放到 `sql/` 目录，首次启动 MySQL 容器时会自动执行：

```bash
mkdir -p sql
# 将 tlias.sql 放入 sql/ 目录
```

### 4. 构建并启动

```bash
docker compose up -d --build
```

执行后依次完成：
1. 拉取 mysql:8.0、nginx:alpine 镜像
2. 按 Dockerfile 构建后端镜像
3. 启动三个容器

### 5. 验证部署

```bash
# 查看容器状态（三个都应为 Up）
docker compose ps

# 查看后端日志
docker compose logs -f app

# 测试接口
curl http://localhost/api/emps
```

浏览器访问 `http://服务器IP`，能正常登录即部署成功。

---

## 五、常用运维命令

| 操作 | 命令 |
|------|------|
| 查看容器状态 | `docker compose ps` |
| 启动所有服务 | `docker compose up -d` |
| 停止所有服务 | `docker compose stop` |
| 重启某个服务 | `docker compose restart app` |
| 查看实时日志 | `docker compose logs -f app` |
| 进入后端容器 | `docker compose exec app sh` |
| 进入 MySQL | `docker compose exec mysql mysql -uroot -p` |
| 重新构建并启动 | `docker compose up -d --build` |
| 停止并删除容器 | `docker compose down` |

---

## 六、常见问题排查

### Q1：后端启动报 `Communications link failure`

**原因**：数据库容器未就绪，后端先启动导致连接失败。

**解决**：`docker-compose.yml` 中已配置 `depends_on` + `healthcheck`，
确保 MySQL 健康后才启动后端。若仍出现问题，检查：

```bash
docker compose logs mysql        # 查看 MySQL 日志
docker compose exec app sh       # 进入后端容器
ping mysql                       # 测试网络连通
```

### Q2：访问前端显示 502 Bad Gateway

**原因**：Nginx 无法连接到后端容器。

**排查**：

```bash
docker compose ps app                       # 后端是否运行
docker compose exec nginx wget -qO- http://app:8080/emps  # 容器间连通性
```

**关键点**：`proxy_pass` 必须使用**服务名** `app`，不能用 `localhost`。

### Q3：刷新前端页面出现 404

**原因**：Vue Router 使用 history 模式，刷新时 Nginx 找不到对应文件。

**解决**：`nginx.conf` 中已配置：

```nginx
location / {
    try_files $uri $uri/ /index.html;
}
```

### Q4：接口请求全部 404

**原因**：`proxy_pass` 路径前缀处理错误。

**关键**：`proxy_pass http://app:8080/;` 末尾的**斜杠**会去掉 `/api` 前缀，
转发到后端的是 `/emps` 而非 `/api/emps`。

### Q5：上传文件失败，提示 413

**原因**：Nginx 请求体大小限制。

**解决**：`nginx.conf` 中 `location /api/` 下配置 `client_max_body_size 100m;`

---

## 七、端口说明

| 服务 | 容器端口 | 宿主机映射 | 说明 |
|------|------|------|------|
| Nginx | 80 | `0.0.0.0:80` | 对外唯一入口 |
| 后端 | 8080 | `127.0.0.1:8080` | 仅本机可访问 |
| MySQL | 3306 | `3306` | 开发期保留，生产建议关闭 |

> **设计说明**：后端与数据库均不直接对外暴露，所有外部请求统一经过 Nginx，
> 减少攻击面，也便于后续接入 HTTPS 与限流。