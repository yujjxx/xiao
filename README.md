# 校园跑腿任务发布与接单系统

一个符合 JavaEE 8 课程基线的 Web 应用，实现校园跑腿任务的发布、接单、结算与评价闭环。

## 技术栈

| 项目 | 版本 / 说明 |
| --- | --- |
| 规范 | JavaEE 8（`javax.*`，Servlet 4.0） |
| 应用服务器 | Apache Tomcat 9.0.124 |
| JDK | 11 |
| 构建 | Maven 3，打包方式 `war` |
| 视图 | JSP + JSTL 1.2 + EL |
| 持久层 | JDBC + MySQL Connector/J 8.4.0 |
| 数据库 | MySQL 8，库名 `campus` |

## 仓库内容说明

- **我的项目（本人原创）**：仓库根目录的 `pom.xml`、`src/`、`sql/`、`DEPLOY.md`、本文档等，技术栈为 JavaEE 8 / Tomcat 9 / JSP / JDBC。
- **搭档的项目（非本人原创）**：`partner-game-config-admin/` 目录，来源 https://github.com/zyjsxh/game-config-admin ，Spring Boot 3 + Vue 3 前后端分离架构。仅用于配对部署验证，已按本机环境做端口与数据库密码适配；说明见 `partner-game-config-admin/README-搭档项目说明.md`。

## 功能

- 用户注册、登录、个人中心（Session 会话）
- 任务发布、任务大厅筛选、任务详情、接单
- 任务状态流转：`OPEN → ACCEPTED → DELIVERED → SETTLED → RATED`
- 订单结算、评价提交与查看
- 联系我们页面、FAQ

## 目录结构

```
pom.xml                       Maven WAR 构建配置
sql/campus.sql                建库建表与演示数据
src/main/java/com/campus/
    bean/                     实体类
    dao/                      JDBC 数据访问层
    service/                  业务逻辑层
    servlet/                  Controller 层（用户、任务、订单、评价、联系）
    util/                     DBManager、EncodingFilter
src/main/resources/db.properties  数据库地址与账号（密码不入库）
src/main/webapp/
    index.jsp                 首页
    contact.jsp               联系我们
    jsp/                      登录、任务大厅、发布、详情、我的订单等页面
    WEB-INF/header.jspf       公共导航
    WEB-INF/web.xml           Servlet 4.0 部署描述文件
    css/style.css             风格样式
```

## 本地运行

1. **导入 IDEA**：以 Maven 项目方式打开本仓库，设置 JDK 11。
2. **初始化数据库**：
   ```bash
   mysql -u root -p < sql/campus.sql
   ```
3. **配置数据库密码
4. **配置 Tomcat 9**：添加 `Tomcat Local`，部署工件 `campus:war exploded`，Application context 填 `/campus`。
5. **启动并访问**：`http://localhost:8080/campus/`

演示账号：`zhangsan` / `lisi` / `wangwu`，密码均为 `123456`。

## 配对部署验证

| 方向 | 状态 | 关键证据 |
| --- | --- | --- |
| 我部署搭档项目 | 成功（本机完整跑通） | `https://github.com/zyjsxh/game-config-admin`；后端 8081 + 前端 5173；`admin / admin123` 登录成功；本仓库 Issues #2 |
| 搭档部署我的项目 | 成功（搭档已独立完成部署） | 本仓库 Issues #1（张雨佳部署 campus 结果记录）；`DEPLOY.md` + `docs/verification/16-部署验证Issue-搭档部署我的项目.png` |

- 搭档项目本机访问：`http://localhost:5173/`；局域网访问：`http://192.168.56.1:5173/`（Vite 以 `--host 0.0.0.0` 启动，未申请公网域名）。
- 本机环境：JDK 21（`D:\JDK-21`）、Maven 3.9.14、Node 22.22.2、MySQL 8。
- 实际卡点：8080 被本人 Tomcat 占用 → 后端改 8081 并同步 Vite 代理；MySQL 默认密码不一致 → 改 `application.yml`；Java `JAVA_HOME` 失效 → 临时指定 JDK 21；Windows 防火墙 → 放行 Node.js。
- 验证记录、命令与截图见 [DEPLOY.md 第六节](DEPLOY.md#六配对部署验证)，截图文件位于 `docs/verification/`。

