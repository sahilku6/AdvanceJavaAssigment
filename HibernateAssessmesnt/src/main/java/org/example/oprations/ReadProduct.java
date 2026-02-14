package org.example.oprations;

import org.example.dao.ProductDao;
import org.example.entity.Product;

import java.util.List;

public class ReadProduct {

    public static void run() {

        List<Product> list = new ProductDao().findAll();

        System.out.println("Reading All the Element");
        list.forEach(p ->
                System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice())
        );
    }
}
