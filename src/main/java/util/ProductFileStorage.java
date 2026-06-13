package com.ecommerce.util;

import com.ecommerce.entity.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductFileStorage {

    private static final String FILE_NAME = "products.dat";

    public static void save(List<Product> products) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            out.writeObject(products);
        } catch (IOException e) {
            throw new RuntimeException("Error saving products to file", e);
        }
    }

    public static List<Product> load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file))) {
            return (List<Product>) in.readObject();
        } catch (Exception e) {
            throw new RuntimeException("Error loading products from file", e);
        }
    }
}