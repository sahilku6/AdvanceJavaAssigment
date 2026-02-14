package org.example.database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static final String CONFIG_FILE = "db.cfg";
    private static final Properties PROPS = new Properties();
    private static boolean initialized = false;

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        init();
        return DriverManager.getConnection(
            PROPS.getProperty("db.url"),
            PROPS.getProperty("db.username"),
            PROPS.getProperty("db.password")
        );
    }

    private static synchronized void init() {
        if (initialized) {
            return;
        }

        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (in == null) {
                throw new IllegalStateException("Missing " + CONFIG_FILE + " on classpath.");
            }
            PROPS.load(in);
            String driver = PROPS.getProperty("db.driver");
            if (driver != null && !driver.isBlank()) {
                Class.forName(driver);
            }
            initialized = true;
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to initialize DB connection.", ex);
        }
    }
}
