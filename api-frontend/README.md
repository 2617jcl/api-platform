# API 开放平台前端

基于 React + Ant Design Pro（Umi Max）实现的 API 开放平台前端，包含接口广场、接口详情与在线调试、登录注册、后台接口管理与调用统计等功能。

## 启动

```bash
npm install
npm run start:dev
```

默认对接本地后端接口服务，接口代码生成配置位于 `config/config.ts` 的 `openapi` 字段（`projectName` 为 `api-backend`），生成代码位于 `src/services/api-backend`。
