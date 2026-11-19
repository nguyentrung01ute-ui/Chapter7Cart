package com.cart.chapter7cart.model;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class Cart implements Serializable {
    private ArrayList<LineItem> items;

    public Cart() {
        items = new ArrayList<>();
    }
    public Cart(ArrayList<LineItem> items) {
        this.items = items;
    }

    public ArrayList<LineItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<LineItem> items) {
        this.items = items;
    }
    // Dùng khi bấm "Add To Cart" từ trang Shop
    public void addItem(LineItem item) {
        if (item == null || item.getProduct() == null || item.getQuantity() <= 0) {
            return;
        }
        String code = item.getProduct().getCode();
        int quantity = item.getQuantity();

        for (LineItem lineItem : items) {
            if(lineItem.getProduct().getCode().equals(code)) {
                lineItem.setQuantity(quantity + lineItem.getQuantity());
                return;
            }
        }
        items.add(item);
    }
    // Dùng khi bấm "Update" từ trang Cart
    public void updateItem(String productCode, int quantity) {
        if (productCode == null) {
            return;
        }
        if (quantity <= 0) {
            return;
        }
        for (LineItem it : items) {
            if (it.getProduct().getCode().equals(productCode)) {
                it.setQuantity(quantity);
                return;
            }
        }
    }
    // Dùng khi bấm "Remove Item"
    public void removeItem(String productCode) {
        if (productCode == null) {
            return;
        }
        items.removeIf(item -> item.getProduct().getCode().equals(productCode));
    }

    // Tổng số sản phẩm (cộng dồn số lượng) cho ${cart.count}
    public int getCount() {
        int count = 0;
        for (LineItem item : items) {
            count += item.getQuantity();
        }
        return count;
    }

    public double getTotal() {
        double sum = 0;

        for (LineItem item : items) {
            sum += item.getTotal();
        }

        return  sum;
    }

    public String getTotalCurrencyFormat() {
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
        return currency.format(this.getTotal());
    }
}
