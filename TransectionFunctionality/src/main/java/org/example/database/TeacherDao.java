package org.example.database;

import org.example.model.Teacher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class TeacherDao {
    public int insert(Connection connection, Teacher teacher) throws Exception {
        String sql = "INSERT INTO teacher (name, subject, email) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, teacher.getName());
            ps.setString(2, teacher.getSubject());
            ps.setString(3, teacher.getEmail());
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
