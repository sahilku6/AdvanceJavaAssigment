package org.example.database;

import org.example.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class StudentDao {
    public int insert(Connection connection, Student student) throws Exception {
        String sql = "INSERT INTO student (name, email) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.executeUpdate();

            try (var rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
}
