# 搭档项目本机运行说明（game-config-admin）

来源：https://github.com/zyjsxh/game-config-admin （commit `255d41c8829f2105c16afc880cb655df69642951`）

## 一、在 IDEA 中直接运行

1. 用 IDEA 打开本目录（项目根目录，不是 `backend` 或 `frontend` 子目录）。
2. IDEA 识别到 `backend/pom.xml` 后会导入 Maven 模块 `game-config-backend`，JDK 选择 21。
3. 右上角运行配置下拉框选择：
   - `Backend GameConfigApplication`：只启动后端（8081）。
   - `Frontend npm dev`：只启动前端（5173）。
   - `Start Partner Project (Backend + Frontend)`：一次启动前后端。
4. 浏览器打开 `http://localhost:5173/`，账号 `admin`，密码 `admin123`。

> 若 `Frontend npm dev` 配置未被 IDEA 识别，可在 IDEA 中右键 `frontend/package.json` → `Show npm Scripts` → 双击 `dev`，效果相同。

## 二、不通过 IDEA 的一键脚本

双击根目录 `run-partner-project.bat`，脚本会依次启动后端与前端，并自动打开浏览器。首次运行会自动 `npm install`；若后端 jar 不存在会自动 `mvn package`。

## 三、本机适配说明

- 后端端口由原项目默认的 8080 改为 **8081**，避免与本人 JavaEE8 项目的 Tomcat 8080 冲突。
- `frontend/vite.config.js` 的 `/api` 代理目标同步改为 `http://localhost:8081`。
- `backend/src/main/resources/application.yml` 的数据库密码改为本机 MySQL 密码 `123456`，数据库 `game_config` 已由 `schema.sql` 与 `data.sql` 初始化。
- JDK 使用 `D:\JDK-21`（系统 `JAVA_HOME` 可能指向失效路径，脚本中已显式覆盖）。

## 四、常见检查

- 后端日志出现 `Tomcat started on port 8081`、`Started GameConfigApplication` 即成功。
- 前端日志出现 `Local: http://localhost:5173/` 即成功。
- 登录接口验证：`curl -X POST -H "Content-Type: application/json" -d "{\"username\":\"admin\",\"password\":\"admin123\"}" http://localhost:8081/api/auth/login` 应返回 code 0 与 JWT。
