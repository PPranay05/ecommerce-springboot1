package com.ecommerce.util;

import com.ecommerce.entity.Product;

import java.io.*;
import java.util.List;

public class ProductFileStorage {

    private static final String FILE_NAME = "products.dat";

    // SAVE PRODUCTS TO FILE (SERIALIZATION)
    public static void save(List<Product> products) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {

            out.writeObject(products);

        } catch (IOException e) {
            throw new RuntimeException("Error saving products to file", e);
        }
    }

    // LOAD PRODUCTS FROM FILE (DESERIALIZATION)
    public static List<Product> load() {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(FILE_NAME))) {

            return (List<Product>) in.readObject();

        } catch (Exception e) {
            throw new RuntimeException("Error loading products from file", e);
        }
    }
}