package com.example.db;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DBConnector {
    private static final Properties props = new Properties();

    static {
        try (InputStream in = DBConnector.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new RuntimeException("Файл db.properties не найден в resources/");
            }
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки db.properties: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password");

        Connection conn = DriverManager.getConnection(url, user, password);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("SET search_path TO " + user);
        }
        return conn;
    }
}
