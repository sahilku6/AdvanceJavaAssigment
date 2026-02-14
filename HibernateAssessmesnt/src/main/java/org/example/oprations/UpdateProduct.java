package org.example.oprations;

import org.example.dao.ProductDao;
import org.example.entity.Product;

public class UpdateProduct {

    public static void run() {

        ProductDao dao = new ProductDao();
        Product product = dao.findById(3L);

        if (product != null) {
            product.setPrice(80000);
            dao.update(product);
            System.out.println("Product is updated");
        }
    }
}
