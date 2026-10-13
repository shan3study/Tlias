# Tlias 企业智能管理系统

基于 Spring Boot 构建的企业级后台管理系统，涵盖员工管理、部门管理、班级管理、学员管理、权限认证、操作日志、数据报表等核心业务模块。

---

## 技术栈

| 分类 | 技术 | 版本 |
|---|---|---|
| 基础框架 | Spring Boot | 4.0.8 |
| 持久层 | MyBatis | 4.0.1 |
| 数据库 | MySQL | 8.x |
| 分页 | PageHelper | 2.1.0 |
| 认证鉴权 | JWT（jjwt） | 0.12.6 |
| 切面编程 | AspectJ | — |
| 对象存储 | Aliyun OSS SDK | 3.18.4 |
| 工具库 | Lombok | 1.18.46 |
| JDK | Java | 21 |
| 构建工具 | Maven | — |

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
    │   └── impl/
    ├── mapper/                    # 数据访问层
    ├── aop/                       # 切面（操作日志）
    ├── interceptor/               # 拦截器（Token 校验）
    ├── Filter/                    # 过滤器（Token 校验）
    ├── exception/                 # 全局异常处理
    ├── config/                    # 配置类
    └── anno/                      # 自定义注解
```

---

## 功能模块

### 1. 认证鉴权
- 基于 JWT 的无状态登录，Token 有效期 2 小时
- 用户登录成功后签发 Token，后续请求通过请求头 `token` 携带
- 拦截器 `TokenInterceptor` 统一校验，ThreadLocal(`CurrentHolder`) 保存当前用户 ID
- 同时提供 Filter 版本的 Token 校验（`TokenFilter`）作为备选方案

### 2. 员工管理
- 条件分页查询（姓名模糊搜索、性别、入职日期范围）
- 批量删除员工（同时清理关联的工作经历数据）
- 添加 / 修改员工（含工作经历批量维护）
- 事务管理：员工基本信息与工作经历在同一事务中操作

### 3. 部门管理
- 部门列表查询、新增、修改、删除
- 单一职责：每个接口对应一个业务操作

### 4. 班级管理
- 分页查询班级列表
- 班级的完整 CRUD 操作

### 5. 学员管理
- 分页查询学员列表
- 学员信息的完整 CRUD 操作
- 违纪扣分处理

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

## 快速开始

### 环境要求
- JDK 21+
- Maven 3.6+
- MySQL 8.x

### 数据库初始化

```sql
CREATE DATABASE IF NOT EXISTS tlias DEFAULT CHARSET utf8mb4;
```

导入建表 SQL（需自行准备 tlias 数据库的建表脚本）。

### 阿里云 OSS 配置

在系统环境变量中设置 AK/SK：

```
OSS_ACCESS_KEY_ID=你的AccessKeyId
OSS_ACCESS_KEY_SECRET=你的AccessKeySecret
```

### 修改配置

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

### 启动项目

```bash
# 先安装父工程和依赖模块
cd tlias-parent
mvn clean install

# 启动主工程
cd ../tlias-web-projectment
mvn spring-boot:run
```

启动后，服务默认运行在 `http://localhost:8080`。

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

- `code`：1 表示成功，0 表示失败
- `msg`：提示信息
- `data`：响应数据（分页查询时包含 `total` 和 `rows`）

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