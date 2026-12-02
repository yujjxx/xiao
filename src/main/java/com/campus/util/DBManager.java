package com.campus.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class DBManager {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = DBManager.class.getResourceAsStream("/db.properties")) {
            if (in != null) {
                PROPS.load(in);
            } else {
                PROPS.setProperty("url", "jdbc:mysql://localhost:3306/campus?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai");
                PROPS.setProperty("user", "root");
                PROPS.setProperty("password", "");
                PROPS.setProperty("driver", "com.mysql.cj.jdbc.Driver");
            }
            // 密码优先取环境变量 / JVM 参数，避免把本机密码写进版本库
            String envPassword = System.getenv("DB_PASSWORD");
            String sysPassword = System.getProperty("db.password");
            if (envPassword != null && !envPassword.isEmpty()) {
                PROPS.setProperty("password", envPassword);
            } else if (sysPassword != null && !sysPassword.isEmpty()) {
                PROPS.setProperty("password", sysPassword);
            }
            Class.forName(PROPS.getProperty("driver"));
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("数据库初始化失败: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                PROPS.getProperty("url"),
                PROPS.getProperty("user"),
                PROPS.getProperty("password")
        );
    }

    public static void close(AutoCloseable... closeables) {
        for (AutoCloseable c : closeables) {
            if (c != null) {
                try { c.close(); } catch (Exception ignored) {}
            }
        }
    }
}

