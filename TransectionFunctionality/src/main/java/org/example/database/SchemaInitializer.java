package org.example.database;

import java.sql.Connection;
import java.sql.Statement;

public class SchemaInitializer {
    private SchemaInitializer() {
    }

    public static void createTables(Connection connection) throws Exception {
        String studentSql =
            "CREATE TABLE IF NOT EXISTS student (" +
            "id INT AUTO_INCREMENT PRIMARY KEY," +
            "name VARCHAR(100) NOT NULL," +
            "email VARCHAR(150) UNIQUE," +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
            ")";

        String teacherSql =
            "CREATE TABLE IF NOT EXISTS teacher (" +
            "id INT AUTO_INCREMENT PRIMARY KEY," +
            "name VARCHAR(100) NOT NULL," +
            "subject VARCHAR(100)," +
            "email VARCHAR(150) UNIQUE," +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
            ")";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(studentSql);
            stmt.execute(teacherSql);
        }
    }
}
