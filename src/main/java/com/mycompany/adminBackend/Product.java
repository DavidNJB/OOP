package com.mycompany.adminBackend;

public class Product {
    private int productId;
    private int storeId;
    private String name;
    private String description;
    private double price;
    private int inventoryQty;

    public Product(int productId, int storeId, String name, String description, double price, int inventoryQty) {
        this.productId = productId;
        this.storeId = storeId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.inventoryQty = inventoryQty;
    }

    public int getProductId() { return productId; }
    public int getStoreId() { return storeId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getInventoryQty() { return inventoryQty; }

    @Override
    public String toString() {
        return "Product{" +
               "productId=" + productId +
               ", storeId=" + storeId +
               ", name='" + name + '\'' +
               ", description='" + description + '\'' +
               ", price=" + price +
               ", inventoryQty=" + inventoryQty +
               '}';
    }
}
