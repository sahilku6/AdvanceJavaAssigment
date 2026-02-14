package org.example;

import org.example.database.DBConnection;
import org.example.database.SchemaInitializer;
import org.example.database.StudentDao;
import org.example.database.TeacherDao;
import org.example.model.Student;
import org.example.model.Teacher;

import java.sql.Connection;

public class App {
    public static void main(String[] args) throws Exception {
        try (Connection connection = DBConnection.getConnection()) {
            SchemaInitializer.createTables(connection);

            StudentDao studentDao = new StudentDao();
            TeacherDao teacherDao = new TeacherDao();

            int studentId = studentDao.insert(connection, new Student("Alice", "alice@example.com"));
            int teacherId = teacherDao.insert(connection, new Teacher("Mr. John", "Math", "john@example.com"));

            System.out.println("Inserted student id: " + studentId);
            System.out.println("Inserted teacher id: " + teacherId);
        }
    }
}
