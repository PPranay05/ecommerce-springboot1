package com.ecommerce.util;

import com.ecommerce.entity.CartItem;

import java.io.*;
import java.util.*;

public class CartFileStorage {

    private static final String FILE_NAME = "cart.dat";

    public static void saveMap(Map<Long, List<CartItem>> cartMap) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            out.writeObject(cartMap);
        } catch (IOException e) {
            throw new RuntimeException("Error saving cart to file", e);
        }
    }

    public static Map<Long, List<CartItem>> loadMap() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new HashMap<>();
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file))) {
            return (Map<Long, List<CartItem>>) in.readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
    }
}