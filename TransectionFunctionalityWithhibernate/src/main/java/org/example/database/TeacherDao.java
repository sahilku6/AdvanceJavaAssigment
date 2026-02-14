package org.example.database;

import org.example.model.Teacher;
import org.hibernate.Session;

public class TeacherDao {

    public void save(Teacher teacher, Session session) {
        session.persist(teacher);
    }
}
