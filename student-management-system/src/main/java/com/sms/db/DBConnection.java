package com.sms.db;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBConnection {

    private static Properties props;

    private DBConnection() { }

    private static synchronized Properties load() throws SQLException {
        if (props != null) {
            return props;
        }
        Properties p = new Properties();
        File file = new File("db.properties");
        try (InputStream in = file.exists()
                ? new FileInputStream(file)
                : DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new SQLException("db.properties not found. Copy db.properties.example to "
                        + "db.properties and enter your MySQL details.");
            }
            p.load(in);
        } catch (IOException e) {
            throw new SQLException("Could not read db.properties: " + e.getMessage(), e);
        }
        props = p;
        return props;
    }

    public static Connection getConnection() throws SQLException {
        Properties p = load();
        try {
            return DriverManager.getConnection(
                    p.getProperty("db.url"),
                    p.getProperty("db.username"),
                    p.getProperty("db.password"));
        } catch (SQLException e) {
            throw new SQLException("Cannot connect to the database. Check that MySQL is running "
                    + "and db.properties is correct.\n(" + e.getMessage() + ")", e);
        }
    }
}
