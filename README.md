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

> 本仓库已按老师要求清空旧的 Spring Boot 3 / Jakarta 版本，仅保留 JavaEE 8 合规实现。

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
    css/style.css             青绿色卡片风格样式
```

## 本地运行

1. **导入 IDEA**：以 Maven 项目方式打开本仓库，设置 JDK 11。
2. **初始化数据库**：
   ```bash
   mysql -u root -p < sql/campus.sql
   ```
3. **配置数据库密码（二选一，不要提交到仓库）**：
   - 环境变量：`DB_PASSWORD=你的本机密码`
   - IDEA 运行配置 VM options：`-Ddb.password=你的本机密码`
4. **配置 Tomcat 9**：添加 `Tomcat Local`，部署工件 `campus:war exploded`，Application context 填 `/campus`。
5. **启动并访问**：`http://localhost:8080/campus/`

演示账号：`zhangsan` / `lisi` / `wangwu`，密码均为 `123456`。

## 配对部署验证

当前状态：**待补**。需要在搭档机器（或外部网络环境）按 `DEPLOY.md` 部署后，补充可访问链接与截图。
