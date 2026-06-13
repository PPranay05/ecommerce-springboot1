package com.ecommerce.util;

import com.ecommerce.entity.Purchase;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PurchaseFileStorage {

    private static final String FILE_NAME = "purchases.dat";

    public static void save(List<Purchase> purchases) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            out.writeObject(purchases);
        } catch (IOException e) {
            throw new RuntimeException("Error saving purchases to file", e);
        }
    }

    public static List<Purchase> load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file))) {
            return (List<Purchase>) in.readObject();
        } catch (Exception e) {
            throw new RuntimeException("Error loading purchases from file", e);
        }
    }
}