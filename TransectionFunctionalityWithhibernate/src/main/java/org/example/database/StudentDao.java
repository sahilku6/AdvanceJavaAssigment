package org.example.database;

import org.example.model.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentDao {

    public void save(Student student, Session session) {
        session.persist(student);
    }
}
