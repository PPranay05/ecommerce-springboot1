package com.ecommerce.util;

import com.ecommerce.entity.Product;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

public class JsonLoader {

    public static List<Product> loadProducts() {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream =
                    JsonLoader.class.getClassLoader()
                            .getResourceAsStream("MOCK_DATA.json");

            if (inputStream == null) {
                throw new RuntimeException("MOCK_DATA.json not found");
            }

            return mapper.readValue(
                    inputStream,
                    new TypeReference<List<Product>>() {}
            );

        } catch (Exception e) {
            throw new RuntimeException("Error loading JSON file", e);
        }
    }
}