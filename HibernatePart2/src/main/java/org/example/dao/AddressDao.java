package org.example.dao;

import org.example.database.HibernateUtil;
import org.example.entity.Address;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AddressDao {

    public void save(Address address) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(address);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
