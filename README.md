# Tlias 企业智能管理系统

> 基于 Spring Boot 4 构建的企业级后台管理系统，采用 Maven 多模块架构，
> 涵盖员工管理、部门管理、班级管理、学员管理、权限认证、操作日志、数据报表等核心业务模块。

<p align="center">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.8-brightgreen" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MyBatis-4.0.1-blue" alt="MyBatis">
  <img src="https://img.shields.io/badge/MySQL-8.x-orange" alt="MySQL">
  <img src="https://img.shields.io/badge/JDK-21-red" alt="JDK">
  <img src="https://img.shields.io/badge/JWT-0.12.6-blueviolet" alt="JWT">
</p>

---

## 目录

- [项目简介](#项目简介)
- [技术栈](#技术栈)
- [项目结构](#项目结构)
- [功能模块](#功能模块)
- [环境要求](#环境要求)
- [快速开始](#快速开始)
- [配置说明](#配置说明)
- [API 接口](#api-接口)
- [统一响应格式](#统一响应格式)
- [关键设计](#关键设计)
- [常见问题排查](#常见问题排查)
- [测试执行建议](#测试执行建议)

---

## 项目简介

Tlias 企业智能管理系统是一个面向培训机构的企业级后台管理系统，用于统一管理员工、部门、班级、学员及其关联数据。

系统设计目标：

- **业务完整**：覆盖组织架构（部门）、人员（员工）、教学单位（班级）、服务对象（学员）四层业务模型
- **安全可靠**：基于 JWT 的无状态鉴权，配合拦截器与过滤器双层校验
- **可观测**：基于 AOP 的操作日志切面，完整记录关键操作的行为链路
- **契约统一**：所有接口返回统一响应结构，降低前端处理与自动化测试的复杂度
- **工程规范**：Maven 多模块拆分，模块职责边界清晰，便于后续扩展与维护

---

## 技术栈

| 分类 | 技术 | 版本 | 用途 |
|---|---|---|---|
| 基础框架 | Spring Boot | 4.0.8 | 应用框架与自动装配 |
| 持久层 | MyBatis | 4.0.1 | ORM 映射与 SQL 执行 |
| 数据库 | MySQL | 8.x | 关系型数据存储 |
| 分页 | PageHelper | 2.1.0 | 物理分页插件 |
| 认证鉴权 | JWT（jjwt） | 0.12.6 | 无状态令牌签发与校验 |
| 切面编程 | AspectJ | — | AOP 操作日志 |
| 对象存储 | Aliyun OSS SDK | 3.18.4 | 文件上传存储 |
| 工具库 | Lombok | 1.18.46 | 简化 POJO 样板代码 |
| JDK | Java | 21 | 运行环境 |
| 构建工具 | Maven | 3.6+ | 项目构建与依赖管理 |

---

## 项目结构

```
web-ai-project3/
├── tlias-parent/                  # 父工程 —— 统一依赖与版本管理
├── tlias-pojo/                    # 实体类模块 —— DTO / VO / 查询参数
├── tlias-utils/                   # 工具模块 —— JWT / OSS / ThreadLocal
└── tlias-web-projectment/         # 主工程 —— 接口 / 业务 / AOP / 配置
    ├── controller/                # 控制器层
    ├── service/                   # 业务逻辑层
    │   └── impl/                  # 业务实现
    ├── mapper/                    # 数据访问层
    ├── aop/                       # 切面（操作日志）
    ├── interceptor/               # 拦截器（Token 校验）
    ├── Filter/                    # 过滤器（Token 校验）
    ├── exception/                 # 全局异常处理
    ├── config/                    # 配置类
    └── anno/                      # 自定义注解
```

### 模块职责说明

| 模块 | 职责 | 依赖关系 |
|------|------|------|
| `tlias-parent` | 统一管理依赖版本、编译插件、编码配置 | 无 |
| `tlias-pojo` | 仅存放数据对象（DTO / VO / 查询参数），不含业务逻辑 | 无 |
| `tlias-utils` | 通用工具类：JWT 工具、OSS 工具、ThreadLocal 持有器 | 可选依赖 pojo |
| `tlias-web-projectment` | 业务实现：Controller / Service / Mapper / AOP / 配置 | 依赖 pojo + utils |

> **拆分原则**：模块间保持**单向依赖**，`web` 依赖 `pojo` 与 `utils`，后两者互不依赖，
> 避免循环引用；`pojo` 与 `utils` 亦可在其他项目中独立复用。

---

## 功能模块

### 1. 认证鉴权

- 基于 JWT 的无状态登录，Token 有效期 2 小时
- 用户登录成功后签发 Token，后续请求通过请求头 `token` 携带
- 拦截器 `TokenInterceptor` 统一校验，`JwtUtils.parseJwt()` 解析后由 `CurrentHolder`（ThreadLocal）保存当前用户 ID
- **同时提供 Filter 版本的 Token 校验（`TokenFilter`）作为备选方案**，用于对比两种切点的行为差异：
  - 拦截器在 DispatcherServlet 之后执行，可获取 HandlerMethod 信息
  - 过滤器在 Servlet 之前执行，粒度更粗但覆盖更早
- ThreadLocal 在请求结束后主动清理，避免线程池复用导致的数据串用

### 2. 员工管理

- 条件分页查询（姓名模糊搜索、性别、入职日期范围）
- 批量删除员工（同时清理关联的工作经历数据）
- 添加 / 修改员工（含工作经历批量维护）
- 查询单个员工详情、查询全部员工列表
- 事务管理：员工基本信息与工作经历在同一事务中操作

### 3. 部门管理

- 部门列表查询、新增、修改、删除、详情查询
- 单一职责：每个接口对应一个业务操作

### 4. 班级管理

- 分页查询班级列表
- 班级的完整 CRUD 操作
- 查询全部班级列表（供下拉选择使用）

### 5. 学员管理

- 分页查询学员列表
- 学员信息的完整 CRUD 操作
- **违纪扣分处理**：`PUT /students/violation/{id}/{score}`，对指定学员执行扣分并更新记录

### 6. 数据报表

- 员工职位人数统计
- 员工性别人数统计
- 班级学员人数统计
- 班级学员学历分布统计

### 7. 操作日志

- AOP 环绕通知 + 自定义 `@Config` 注解记录操作日志
- 记录内容：操作人、操作时间、类名、方法名、参数、返回值、耗时
- 日志持久化到数据库，支持分页查询

### 8. 文件上传

- 对接阿里云 OSS 对象存储
- 自动按日期（`yyyy/MM`）分目录存储，UUID 重命名防冲突

### 9. 全局异常处理

- `@RestControllerAdvice` 统一拦截 Controller 异常
- 分类处理：通用异常、唯一约束冲突异常、业务异常
- 返回统一 JSON 格式（`Result` 类）

---

## 环境要求

| 依赖 | 最低版本 | 检查命令 | 说明 |
|------|------|------|------|
| JDK | **21** | `java -version` | 项目基于 JDK 21，低于该版本无法编译 |
| Maven | 3.6 | `mvn -v` | 项目构建 |
| MySQL | 8.x | `mysql --version` | 数据库 |

> ⚠️ **注意**：项目使用 JDK 21，若本地为 JDK 17 或更低版本，构建时会报 `Unsupported class file major version` 错误。

---

## 快速开始

### 1. 数据库初始化

```sql
CREATE DATABASE IF NOT EXISTS tlias DEFAULT CHARSET utf8mb4;
```

导入建表 SQL（需自行准备 tlias 数据库的建表脚本）。

### 2. 阿里云 OSS 配置

在**系统环境变量**中设置 AK/SK（推荐方式，避免密钥硬编码）：

```
OSS_ACCESS_KEY_ID=你的AccessKeyId
OSS_ACCESS_KEY_SECRET=你的AccessKeySecret
```

> **为什么用环境变量**：AccessKey 属于敏感凭证，硬编码在配置文件中一旦提交到 Git 会导致泄露。

### 3. 修改配置

编辑 `tlias-web-projectment/src/main/resources/application.yaml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/tlias
    username: root
    password: 你的密码

aliyun:
  oss:
    endpoint: https://oss-cn-beijing.aliyuncs.com
    bucket-name: 你的Bucket名称
    region: cn-beijing
```

### 4. 启动项目

```bash
# 先安装父工程和依赖模块
cd tlias-parent
mvn clean install

# 启动主工程
cd ../tlias-web-projectment
mvn spring-boot:run
```

启动后，服务默认运行在 `http://localhost:8080`。

### 5. 验证启动

```bash
# 验证服务是否响应
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"123456"}'

# 预期返回
# {"code":1,"msg":"success","data":{"id":1,"username":"admin","token":"eyJhbGci..."}}
```

---

## 配置说明

### 核心配置项

| 配置项 | 默认值 | 是否必填 | 说明 |
|--------|--------|------|------|
| `server.port` | 8080 | 否 | 应用服务端口 |
| `spring.datasource.url` | — | **是** | MySQL 连接地址，需指定库名 `tlias` |
| `spring.datasource.username` | — | **是** | 数据库用户名 |
| `spring.datasource.password` | — | **是** | 数据库密码 |
| `aliyun.oss.endpoint` | — | 是（上传功能） | OSS 服务地域节点 |
| `aliyun.oss.bucket-name` | — | 是（上传功能） | OSS Bucket 名称 |
| `aliyun.oss.region` | — | 是（上传功能） | OSS 地域标识 |
| `OSS_ACCESS_KEY_ID` | — | 是（上传功能） | 环境变量，阿里云 AccessKeyId |
| `OSS_ACCESS_KEY_SECRET` | — | 是（上传功能） | 环境变量，阿里云 AccessKeySecret |

### 敏感信息管理规范

> ⚠️ **禁止将 AK/SK 硬编码在配置文件中提交到 Git**

| 环境 | 推荐做法 |
|------|------|
| 本地开发 | 系统环境变量，或用 `application-local.yaml` 并加入 `.gitignore` |
| 测试环境 | CI/CD 平台的环境变量或密钥管理 |
| 生产环境 | 密钥管理服务或服务器环境变量 |

`.gitignore` 中应包含：

```
application-local.yaml
*.log
target/
.idea/
*.iml
```

---

## API 接口

### 登录

| 方法 | 路径 | 说明 |
|---|---|---|
| POST | `/login` | 用户登录，返回 Token |

### 员工管理

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | `/emps` | 条件分页查询员工 |
| POST | `/emps` | 添加员工 |
| PUT | `/emps` | 修改员工 |
| DELETE | `/emps` | 批量删除员工 |
| GET | `/emps/{id}` | 查询员工详情 |
| GET | `/emps/list` | 查询所有员工 |

### 部门管理

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | `/depts` | 查询所有部门 |
| POST | `/depts` | 添加部门 |
| PUT | `/depts` | 修改部门 |
| DELETE | `/depts` | 删除部门 |
| GET | `/depts/{id}` | 查询部门详情 |

### 班级管理

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | `/clazzs` | 分页查询班级 |
| POST | `/clazzs` | 添加班级 |
| PUT | `/clazzs` | 修改班级 |
| DELETE | `/clazzs/{id}` | 删除班级 |
| GET | `/clazzs/{id}` | 查询班级详情 |
| GET | `/clazzs/list` | 查询所有班级 |

### 学员管理

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | `/students` | 分页查询学员 |
| POST | `/students` | 添加学员 |
| PUT | `/students` | 修改学员 |
| DELETE | `/students/{ids}` | 批量删除学员 |
| GET | `/students/{id}` | 查询学员详情 |
| PUT | `/students/violation/{id}/{score}` | 违纪扣分 |

### 数据报表

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | `/report/empJobData` | 员工职位人数统计 |
| GET | `/report/empGenderData` | 员工性别人数统计 |
| GET | `/report/studentCountData` | 班级学员人数统计 |
| GET | `/report/studentDegreeData` | 学员学历分布统计 |

### 文件上传

| 方法 | 路径 | 说明 |
|---|---|---|
| POST | `/upload` | 上传文件到阿里云 OSS |

### 操作日志

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | `/log/page` | 分页查询操作日志 |

---

## 统一响应格式

所有接口返回统一的 JSON 结构：

```json
{
  "code": 1,
  "msg": "success",
  "data": {}
}
```

| 字段 | 类型 | 说明 |
|------|------|------|
| `code` | Integer | `1` 表示成功，`0` 表示失败 |
| `msg` | String | 提示信息，失败时为具体原因 |
| `data` | Object / Array / null | 响应数据；分页查询时包含 `total` 与 `rows` |

### 分页返回结构

```json
{
  "code": 1,
  "msg": "success",
  "data": {
    "total": 128,
    "rows": [ { }, { } ]
  }
}
```

> **测试提示**：断言时必须**同时校验 HTTP 状态码与 `code` 字段**。HTTP 200 不代表业务成功。

---

## 关键设计

### JWT 鉴权流程

```
客户端                         服务端
  │                              │
  │  POST /login {username, pwd} │
  │─────────────────────────────>│  验证用户名密码
  │  {token, id, username}       │  生成 JWT (含过期时间 2h)
  │<─────────────────────────────│
  │                              │
  │  GET /emps  Header: token    │
  │─────────────────────────────>│  TokenInterceptor 拦截
  │                              │  JwtUtils.parseJwt() 解析
  │                              │  CurrentHolder 存放用户 ID
  │  {code:1, data:[...]}        │
  │<─────────────────────────────│
```

### AOP 操作日志链路

```
请求 → TokenInterceptor(鉴权) → Controller → @Config 注解方法
                                                  │
                                     OperationLogAscept.around()
                                                  │
                                   记录: 操作人/耗时/参数/返回值
                                                  │
                                    OperateLogMapper.insert()
```

### 异常处理层级

```
Controller 抛出异常
       │
       ▼
@RestControllerAdvice GlobalExceptionHandler
       │
       ├── BusinessException        → 业务异常 → 友好提示
       ├── DuplicateKeyException    → 唯一约束冲突 → 字段名提取
       └── Exception                → 兜底 → "程序出错了"
```

### 拦截器与过滤器双校验设计

| 方案 | 执行时机 | 优点 | 缺点 |
|------|------|------|------|
| `TokenInterceptor` | DispatcherServlet 之后、Controller 之前 | 能拿到 HandlerMethod，可做细粒度控制 | 覆盖不到静态资源 |
| `TokenFilter` | 所有请求进入 Servlet 之前 | 覆盖全面，能拦截所有请求 | 无法获取业务层上下文 |

> **设计取舍**：生产环境选用拦截器方案，因其能按接口做差异化鉴权；
> Filter 版本保留作为对比实现，用于理解两种切点的行为差异。

---

## 常见问题排查

### Q1：启动报 `Unsupported class file major version`

**原因**：JDK 版本低于 21。

**解决**：

```bash
java -version   # 确认是否为 21
# 检查 IDEA：File → Project Structure → Project SDK
```

### Q2：启动报 `Table 'tlias.emp' doesn't exist`

**原因**：数据库未初始化或未导入建表脚本。

**解决**：

```sql
USE tlias;
SHOW TABLES;   -- 确认表是否存在
```

若为空，执行建表 SQL 后重启。

### Q3：构建报 `Could not resolve dependencies for project tlias-web-projectment`

**原因**：父工程与依赖模块未安装到本地仓库。

**解决**：

```bash
# 必须先安装父工程
cd tlias-parent
mvn clean install

# 再启动主工程
cd ../tlias-web-projectment
mvn spring-boot:run
```

### Q4：接口返回 401，提示未登录

**排查步骤**：

1. 确认登录接口返回的 `data.token` 已保存
2. 确认后续请求在**请求头**中携带了 `token` 字段（注意是小写 `token`，非 `Authorization`）
3. 检查 Token 是否超过 2 小时有效期
4. 在浏览器 Network 面板确认请求头是否真的带上了

### Q5：新增员工提示「姓名已存在」

**原因**：`emp` 表中 `name` 字段有唯一约束。

**解决**：更换姓名，或在姓名后加区分后缀。

### Q6：上传文件失败

| 检查项 | 说明 |
|------|------|
| 环境变量是否生效 | 确认 `OSS_ACCESS_KEY_ID` / `OSS_ACCESS_KEY_SECRET` 已设置，并重启 IDE |
| Bucket 是否存在 | 确认 Bucket 名称与地域一致 |
| Bucket 权限 | 需设置为「公共读」或配置 CORS |
| Endpoint 是否匹配地域 | 北京地域应为 `oss-cn-beijing.aliyuncs.com` |

### Q7：Maven 构建长时间卡住

**解决**：配置国内镜像源，修改 `~/.m2/settings.xml`：

```xml
<mirrors>
  <mirror>
    <id>aliyun</id>
    <mirrorOf>central</mirrorOf>
    <url>https://maven.aliyun.com/repository/public</url>
  </mirror>
</mirrors>
```

### Q8：端口 8080 被占用

```bash
# Windows
netstat -ano | findstr :8080

# Linux / Mac
lsof -i :8080
```

或修改 `application.yaml`：

```yaml
server:
  port: 8081
```

---

## 测试执行建议

> 本节为项目自测过程中沉淀的实践经验，供测试用例设计与回归参考。

### 1. 核心测试范围

| 优先级 | 模块 | 理由 |
|------|------|------|
| P0 | 登录 / 鉴权 | 全链路依赖，失效则系统不可用 |
| P0 | 员工增删改查 | 核心业务，使用频率最高 |
| P0 | 员工批量删除 | 涉及级联删除，数据一致性风险高 |
| P1 | 部门 / 班级 / 学员管理 | 常规 CRUD |
| P1 | 文件上传 | 依赖外部服务，易受配置影响 |
| P2 | 数据报表 | 只读，但需校验数据准确性 |
| P2 | 操作日志 | 需校验日志是否完整记录 |

### 2. 重点测试场景

#### 级联删除的数据一致性

删除员工时需同步清理其工作经历，**必须通过 SQL 二次校验**：

```sql
-- 删除前记录工作经历数量
SELECT COUNT(*) FROM emp_expr WHERE emp_id = 1;

-- 执行删除后再次查询，应为 0
SELECT COUNT(*) FROM emp_expr WHERE emp_id = 1;
```

#### 鉴权异常场景

| 场景 | 预期 |
|------|------|
| 不携带 token | 401 |
| token 篡改（改动任意字符） | 401 |
| token 过期 | 401 |
| token 为其他用户签发 | 返回该用户权限范围的数据 |

#### 分页边界场景

| 场景 | 预期 |
|------|------|
| `page=1` | 返回第一页 |
| `page` 超出总页数 | `rows` 为空数组，`total` 正确 |
| 空结果集 | `rows` 为 `[]`，非 `null` |
| `pageSize` 极大值 | 服务端应有上限保护 |

#### 文件上传边界场景

| 场景 | 预期 |
|------|------|
| 正常图片上传 | 返回可访问 URL |
| 空文件 | 应拒绝 |
| 超大文件 | 应有大小限制 |
| 同名文件连续上传 | UUID 不同，互不覆盖 |

### 3. 回归测试清单

每次代码变更后建议至少回归：

1. 登录（含 Token 失效场景）
2. 员工分页查询
3. 员工新增（含工作经历）
4. 员工批量删除 + 级联数据校验
5. 文件上传
6. 接口统一响应结构是否保持一致

---

## 联系方式

- 作者：钟杉
- 邮箱：3271501514@qq.com
- 项目地址：https://github.com/shan3study/tlias-frontend

如有问题或建议，欢迎通过 Issue 反馈。