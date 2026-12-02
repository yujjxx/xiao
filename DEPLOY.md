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

当前状态：**待补**。需在搭档环境按上述步骤独立部署，并记录：

1. 搭档仓库地址与 commit 哈希
2. 外部可访问的部署链接
3. 首页、任务大厅、结算页截图
4. 双方互相检查后的问题记录

