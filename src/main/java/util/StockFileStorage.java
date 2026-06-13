package com.ecommerce.util;

import com.ecommerce.entity.Stock;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StockFileStorage {

    private static final String FILE_NAME = "stock.dat";

    public static void save(List<Stock> stockList) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            out.writeObject(stockList);
        } catch (IOException e) {
            throw new RuntimeException("Error saving stock to file", e);
        }
    }

    public static List<Stock> load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file))) {
            return (List<Stock>) in.readObject();
        } catch (Exception e) {
            throw new RuntimeException("Error loading stock from file", e);
        }
    }
}