# 搭档的项目：game-config-admin（游戏角色数值与成长配置后台）

> **标注：本项目为搭档的项目，非本人原创。** 本人原创项目位于本仓库根目录（`pom.xml`、`src/`、`sql/`、`DEPLOY.md` 等，JavaEE 8 / Tomcat 9 合规版）。

- 原始仓库：https://github.com/zyjsxh/game-config-admin
- 验证 commit：`255d41c8829f2105c16afc880cb655df69642951`
- 技术栈：Spring Boot 3.4.5 + Java 21 + MyBatis-Plus + JWT + Aviator + Vue 3 + Element Plus + ECharts
- 目录：`backend/`（后端）、`frontend/`（前端）、`docs/`（原项目设计说明）

## 本人本机验证结果

已在本人电脑完成独立部署并验证：后端端口 8081、前端端口 5173，`admin / admin123` 登录成功，仪表盘与角色管理页正常显示。证据见本仓库根目录 `DEPLOY.md` 第六节与 `docs/verification/` 截图。

## 为了在本机运行所做的适配

1. `backend/src/main/resources/application.yml`
   - `server.port` 由 8080 改为 **8081**（避开本人 JavaEE8 项目 Tomcat 占用的 8080）。
   - 数据库密码改为环境变量占位符 `${DB_PASSWORD:12345678}`。在本机运行时设置 `DB_PASSWORD=123456`，或按本机 MySQL 实际密码修改。
2. `frontend/vite.config.js`
   - `/api` 代理 target 改为 `http://localhost:8081`，与后端端口保持一致。

## 数据库与启动

数据库 `game_config` 由 `backend/src/main/resources/db/schema.sql` 与 `data.sql` 初始化。

```bash
# 后端（需 JDK 21）
cd backend
mvn -q -DskipTests package
java -jar target/game-config-backend-1.0.0.jar --server.port=8081

# 前端（需 Node.js）
cd ../frontend
npm install
npm run dev -- --host 0.0.0.0
```

访问 `http://localhost:5173/`，账号 `admin`，密码 `admin123`。

更详细的 IDEA 运行配置与一键脚本说明见同目录 `README-本机运行.md`。原始项目的完整说明见 `README.md`。
