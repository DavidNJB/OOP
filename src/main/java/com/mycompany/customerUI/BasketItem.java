package com.mycompany.customerUI;

public class BasketItem {
    private String name;
    private int quantity;
    private double price;

    public BasketItem(String name, int quantity, double price) {
        if (quantity < 0 || price < 0) {
            throw new IllegalArgumentException("Quantity and price must be non-negative.");
        }
        
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return this.price * this.quantity;
    }

    @Override
    public String toString() {
        return name + " x" + quantity + " - $" + String.format("%.2f", getTotalPrice());
    }
}
