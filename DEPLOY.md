# 部署说明（DEPLOY）

## 本机环境基线

- JDK 11.0.33.1
- Maven 3.9.14
- Apache Tomcat 9.0.124
- MySQL 8
- IDEA 2026.1（Ultimate 试用过期时 JavaEE 插件可能不可用，可直接用本机 Tomcat 部署）

## 一、数据库初始化

```bash
mysql -u root -p < sql/campus.sql
```

脚本会创建 `campus` 库以及 `user`、`task`、`order_info`、`review` 四张表，并插入演示数据。

## 二、配置数据库密码

`src/main/resources/db.properties` 中不保存真实密码。运行时按以下优先级读取：

1. 环境变量 `DB_PASSWORD`
2. JVM 系统属性 `-Ddb.password=...`

IDEA 中设置方式：Run/Debug Configurations → Tomcat Server → Server → VM options，填入 `-Ddb.password=你的本机密码`。

## 三、IDEA 部署

1. `File → Open` 选择仓库根目录，按 Maven 项目导入。
2. `File → Project Structure → Project → SDK` 选择 JDK 11。
3. `File → Settings → Application Servers` 添加 Tomcat Home：`D:\apache-tomcat-9.0.124`（按本机实际路径）。
4. `Run → Edit Configurations → + → Tomcat Server → Local`。
5. Deployment 页添加工件 `campus:war exploded`，Application context 设为 `/campus`。
6. 点击绿色三角运行，浏览器访问 `http://localhost:8080/campus/`。

## 四、命令行构建与部署

```bash
export JAVA_HOME=/path/to/jdk-11
mvn -DskipTests package
cp target/campus.war $CATALINA_HOME/webapps/campus.war
$CATALINA_HOME/bin/catalina.bat run
```

访问 `http://localhost:8080/campus/`（war 文件名决定上下文路径）。

## 五、常见问题

- **端口占用**：8080 被其他进程占用时，修改 `conf/server.xml` 的 `Connector port`，或先结束占用进程。
- **JSP 中文乱码**：本仓库已在 `web.xml` 配置全局 JSP 编码，JSP 首行也声明了 `UTF-8`。
- **CSS 不生效**：`EncodingFilter` 只处理动态请求；如果仍显示为纯文字，按 `Ctrl+Shift+R` 强制刷新浏览器缓存。
- **登录失败**：确认数据库密码已通过环境变量或 VM 参数传入，且 `campus.sql` 已导入。

## 六、配对部署验证

### 6.1 验证对象与结论

| 项目 | 内容 |
| --- | --- |
| 搭档仓库 | `https://github.com/zyjsxh/game-config-admin`（源码副本已作为“搭档的项目”收入本仓库 `partner-game-config-admin/`） |
| 验证 commit | `255d41c8829f2105c16afc880cb655df69642951`（HEAD） |
| 搭档技术栈 | Spring Boot 3.4.5 + Java 21 + MyBatis-Plus + JWT + Aviator + Vue 3 + Element Plus + ECharts |
| 本人技术栈 | JavaEE 8 / `javax.*` / Tomcat 9 / JSP + JDBC（未因部署搭档项目而改变基线） |
| 验证结论 | 我部署搭档项目：**成功**（Issues #2）；搭档部署我的项目：**成功**（Issues #1） |

### 6.2 我部署搭档项目：环境与端口

| 项目 | 本机实际值 | 验证方式 |
| --- | --- | --- |
| 操作系统 | Windows 11 | 系统属性 |
| JDK | Oracle JDK 21.0.12.1（`D:\JDK-21`） | `java -version` |
| Maven | 3.9.14 | `mvn -v` |
| Node / npm | Node 22.22.2 / npm 10.9.7 | `node -v`、`npm -v` |
| MySQL | 8.0.37（3306） | `select version()` |
| 后端端口 | 8081（避开本人 Tomcat 占用的 8080） | `netstat -ano`、启动日志 |
| 前端端口 | 5173 | `netstat -ano`、Vite 输出 |

访问地址：本机 `http://localhost:5173/`；局域网 `http://192.168.56.1:5173/`（`npm run dev -- --host 0.0.0.0`，未申请公网域名）。

### 6.3 实际卡点与处理记录

| 预判 / 实际卡点 | 处理方式 |
| --- | --- |
| 系统 `JAVA_HOME` 指向失效的 `D:\jdkk`，Maven 报 JAVA_HOME 错误 | 临时设置 `JAVA_HOME=D:\JDK-21` 后 `mvn -DskipTests package` 通过 |
| 搭档默认数据库密码 `12345678` 与本机 MySQL 密码 `123456` 不一致 | 导入 `db/schema.sql`、`db/data.sql` 后把 `application.yml` 中 password 改为本机密码，HikariPool 正常连接 `game_config` |
| 8080 被本人项目 Tomcat 9 占用 | 后端改为 `server.port=8081`，同时把 `frontend/vite.config.js` 中 `/api` 代理 target 改为 `http://localhost:8081` |
| Windows 防火墙拦截 Node.js | 弹出提示时选择“允许专用网络和公用网络”，`http://localhost:5173/` 正常访问 |

### 6.4 关键命令

```bash
# 1. 初始化数据库（密码按本机实际修改）
mysql -uroot -p123456 --default-character-set=utf8mb4 < backend/src/main/resources/db/schema.sql
mysql -uroot -p123456 --default-character-set=utf8mb4 < backend/src/main/resources/db/data.sql

# 2. 修改 backend/src/main/resources/application.yml：server.port=8081，password=本机密码
#    修改 frontend/vite.config.js：/api 代理 target=http://localhost:8081

# 3. 编译并启动后端（需 JDK 21）
export JAVA_HOME=/d/JDK-21
cd backend && mvn -q -DskipTests package
java -jar target/game-config-backend-1.0.0.jar --server.port=8081

# 4. 启动前端并验证
cd frontend && npm install && npm run dev -- --host 0.0.0.0
curl -X POST -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}' \
  http://localhost:8081/api/auth/login
```

登录接口返回 `{"code":0,"message":"success",...}` 与 JWT；后端日志出现 `Tomcat started on port 8081`、`Started GameConfigApplication`，HikariPool 成功连接 `game_config` 库。

### 6.5 功能验证与截图

用 `admin / admin123` 登录前端后：仪表盘显示 4 个游戏角色、7 个属性字典、7 条成长曲线、4 条公式定义，ECharts 趋势图正常渲染；角色管理页显示 4 条示例角色（圣歌辅助、鹰眼射手、烈焰法师、晨曦骑士），数值预览、导出 JSON、配置成长、版本、删除等操作按钮均可用，说明前后端接口联通正常。

![搭档项目登录页](docs/verification/13-搭档项目部署-登录页.png)

![搭档项目仪表盘](docs/verification/11-搭档项目部署-仪表盘.png)

![搭档项目角色管理](docs/verification/12-搭档项目部署-角色管理.png)

![防火墙放行 Node.js](docs/verification/14-搭档项目部署-防火墙放行.png)

![部署验证 Issue：肖霄独立部署 game-config-admin](docs/verification/15-部署验证Issue-我部署搭档项目.png)

以上流程已在本仓库 Issues #2 中以“部署验证：肖霄独立部署 game-config-admin 结果记录”留痕。

### 6.6 搭档部署我的项目

本人项目仓库 `https://github.com/yujjxx/xiao`，部署前置条件、数据库初始化、密码外置方式、IDEA/命令行部署步骤与常见问题均已在本文档第一至第五节写明，并随实验六材料包提供配对部署操作清单。搭档张雨佳已按文档独立完成 campus 部署，登录与任务大厅验证通过，并在本仓库 Issues #1 留下“部署验证：张雨佳独立部署 campus 结果记录”；证据见下图。

![部署验证 Issue：张雨佳独立部署 campus](docs/verification/16-部署验证Issue-搭档部署我的项目.png)

### 6.7 本次验证的边界

- 可访问链接为本机/局域网地址，没有公网域名；换机器部署需按本节重新准备 JDK 21、Node 与 MySQL。
- 搭档项目是 Spring Boot + Vue 前后端分离架构，与本人的 JavaEE 8 / Tomcat 9 基线不同，仅作为配对部署交叉验证对象，不合并进本人项目。
- 上述截图与命令均来自本机的真实部署操作；搭档侧结果以本仓库 Issues #1 为准，未另行推定。

