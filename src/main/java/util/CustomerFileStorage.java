package com.ecommerce.util;

import com.ecommerce.entity.Customer;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerFileStorage {

    private static final String FILE_NAME = "customers.dat";

    public static void save(List<Customer> customers) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            out.writeObject(customers);
        } catch (IOException e) {
            throw new RuntimeException("Error saving customers to file", e);
        }
    }

    public static List<Customer> load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file))) {
            return (List<Customer>) in.readObject();
        } catch (Exception e) {
            throw new RuntimeException("Error loading customers from file", e);
        }
    }
}