package org.example;

import org.example.dao.AddressDao;
import org.example.dao.UserDao;
import org.example.database.HibernateUtil;
import org.example.entity.Address;
import org.example.entity.User;

public class App {

    public static void main(String[] args) {

        AddressDao addressDao = new AddressDao();
        UserDao userDao = new UserDao();

        try {

            Address address = new Address(
                    "MG Road",
                    "Pune",
                    "Maharashtra",
                    411001,
                    18.5204,
                    73.8567
            );

            addressDao.save(address);

            User user = new User(
                    "Sahil Kumar",
                    "sahil.kumar@example.com"
            );

            userDao.save(user);

            System.out.println("Data inserted successfully!");

        } finally {
            HibernateUtil.shutdown();
        }
    }
}
