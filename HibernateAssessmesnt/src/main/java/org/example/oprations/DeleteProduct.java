package org.example.oprations;

import org.example.dao.ProductDao;
import org.example.entity.Product;

public class DeleteProduct {

    public static void run() {

        ProductDao dao = new ProductDao();
        Product product = dao.findById(2L);

        if (product != null) {
            dao.delete(product);
            System.out.println("Deleted the Product");
        }
    }
}
