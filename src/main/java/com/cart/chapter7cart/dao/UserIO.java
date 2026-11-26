package com.cart.chapter7cart.dao;

import com.cart.chapter7cart.model.User;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class UserIO {

    public static synchronized void add(User user, String filepath) throws IOException {
        if (filepath == null || user == null) {
            return;
        }
        File file = new File(filepath);
        try (PrintWriter out = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(file, true), StandardCharsets.UTF_8))) {
            out.println(user.getEmail() + "|" + user.getFirstName() + "|" + user.getLastName());
        }
    }

    public static synchronized User getUser(String email, String filepath) throws IOException {
        for (User user : getUsers(filepath)) {
            if (email != null && email.equalsIgnoreCase(user.getEmail())) {
                return user;
            }
        }
        return null;
    }

    public static synchronized ArrayList<User> getUsers(String filepath) throws IOException {
        ArrayList<User> users = new ArrayList<>();
        if (filepath == null) {
            return users;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return users;
        }
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line = in.readLine();
            while (line != null) {
                if (!line.trim().isEmpty()) {
                    StringTokenizer t = new StringTokenizer(line, "|");
                    if (t.countTokens() >= 3) {
                        String email = t.nextToken().trim();
                        String firstName = t.nextToken().trim();
                        String lastName = t.nextToken().trim();
                        users.add(new User(firstName, lastName, email));
                    }
                }
                line = in.readLine();
            }
        }
        return users;
    }
}
