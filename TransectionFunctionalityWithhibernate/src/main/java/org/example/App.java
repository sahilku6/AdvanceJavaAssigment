package org.example;

import org.example.database.HibernateUtil;
import org.example.database.StudentDao;
import org.example.database.TeacherDao;
import org.example.model.Student;
import org.example.model.Teacher;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            StudentDao studentDao = new StudentDao();
            TeacherDao teacherDao = new TeacherDao();

            Student student = new Student("John", 20);
            Teacher teacher = new Teacher("Smith", "Math");

            studentDao.save(student, session);
            teacherDao.save(teacher, session);

            tx.commit();
            System.out.println("Transaction Successful");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Transaction Failed: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}
