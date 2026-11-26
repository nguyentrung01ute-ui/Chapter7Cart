package com.cart.chapter7cart.dao;

import com.cart.chapter7cart.model.Product;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class ProductIO {
    public static ArrayList<Product> getProducts(String filePath) {
        ArrayList<Product> products = new ArrayList<>();

        if (filePath == null) {
            return products;
        }
        File file = new File(filePath);
        if (!file.exists()) {
            return products;
        }

        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                StringTokenizer t = new StringTokenizer(line, "|");
                if (t.countTokens() >= 3) {
                    String code = t.nextToken().trim();
                    String description = t.nextToken().trim();
                    double price = Double.parseDouble(t.nextToken().trim());
                    products.add(new Product(code, description, price));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return products;
    }

    public static Product getProduct(String code, String filePath) {
        if (code == null) {
            return null;
        }

        for (Product product : getProducts(filePath)) {
            if (product.getCode().equals(code.trim())) {
                return product;
            }
        }
        return null;
    }
}
