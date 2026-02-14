package org.example;

import org.example.dao.AddressDao;
import org.example.dao.UserDao;
import org.example.database.HibernateUtil;
import org.example.entity.Address;
import org.example.entity.User;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class App {

    public static void main(String[] args) {

        AddressDao addressDao = new AddressDao();
        UserDao userDao = new UserDao();

        try {

            byte[] image1 = Files.readAllBytes(Path.of("src/main/resources/img.jpg"));
            byte[] image2 = Files.readAllBytes(Path.of("src/main/resources/newImg.jpg"));
            byte[] image3 = Files.readAllBytes(Path.of("src/main/resources/SahilIMG.jpeg"));

            Address address1 = new Address(
                    "MG Road",
                    "Pune",
                    "Maharashtra",
                    411001,
                    18.5204,
                    73.8567,
                    LocalDate.now(),
                    image1
            );

            Address address2 = new Address(
                    "Sector 18",
                    "Noida",
                    "Uttar Pradesh",
                    201301,
                    28.5706,
                    77.3272,
                    LocalDate.now(),
                    image2
            );

            Address address3 = new Address(
                    "Banjara Hills",
                    "Hyderabad",
                    "Telangana",
                    500034,
                    17.4126,
                    78.4071,
                    LocalDate.now(),
                    image3
            );

            addressDao.save(address1);
            addressDao.save(address2);
            addressDao.save(address3);

            User user1 = new User("Sahil Kumar", "sahil.kumar@example.com");
            User user2 = new User("Aisha Khan", "aisha.khan@example.com");
            User user3 = new User("Rohan Mehta", "rohan.mehta@example.com");

            userDao.save(user1);
            userDao.save(user2);
            userDao.save(user3);

            System.out.println("3 addresses and 3 users inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
