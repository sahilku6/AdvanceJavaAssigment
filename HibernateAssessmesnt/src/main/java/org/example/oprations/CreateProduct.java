package org.example.oprations;

import org.example.dao.ProductDao;
import org.example.entity.Product;

public class CreateProduct {

    public static void run() {

        Product product = new Product(
                "Tv",
                "Gaming TV",
                "Electronic",
                10,
                75000,
                "TV123",
                true
        );

        new ProductDao().save(product);
        System.out.println("Creating Product");
    }
}
