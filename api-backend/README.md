# API 开放平台

一个提供 API 接口供开发者调用的开放平台，支持接口接入发布、在线调试、调用权限管理、调用次数统计以及客户端 SDK 调用。

## 模块结构

- `api-common`：公共模块，包含实体类、VO、枚举及内部服务接口（Dubbo）。
- `api-client-sdk`：客户端 SDK，封装接口调用与签名鉴权逻辑，支持 Spring Boot 自动装配。
- `api-gateway`：API 网关（Spring Cloud Gateway，端口 `8090`），负责请求转发、签名校验、权限与调用次数检查。
- `api-interface`：示例接口服务（端口 `8123`），提供名称查询等演示接口。
- 根工程（`api-backend`）：主后端服务（端口 `7529`，上下文路径 `/api`），负责用户、接口管理、调用记录与统计分析。

## 技术栈

- 后端：Spring Boot 2.7、Spring Cloud Gateway 2021.0.5、Dubbo 3.0、Nacos、MyBatis-Plus、MySQL、Redis、Knife4j、Lombok、Hutool
- 前端：`../api-frontend`（React + Ant Design Pro + Umi Max）

## 本地运行

1. 启动依赖中间件：MySQL、Redis、Nacos。
2. 初始化数据库：执行 `sql/create_table.sql`（默认连接本地库 `api_platform`，可在 `application.yml` 中调整账号密码）。
3. 安装公共模块与 SDK 到本地 Maven 仓库：
   ```bash
   mvn -f api-common/pom.xml clean install
   mvn -f api-client-sdk/pom.xml clean install
   ```
4. 依次启动根工程 `MyApplication`、`api-gateway` 的 `ApiGatewayApplication`、`api-interface` 的 `ApiInterfaceApplication`。

## SDK 配置

客户端配置前缀为 `api.client`：

```yaml
api:
  client:
    access-key: 你的accessKey
    secret-key: 你的secretKey
```

在代码中注入 `ApiClient` 即可发起接口调用。
