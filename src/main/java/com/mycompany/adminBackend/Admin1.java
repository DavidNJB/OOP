package com.mycompany.adminBackend;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.*;
import org.json.*;

public class Admin1 implements DBOperations{
    String dbname = "root";
    String dbpass = "admin123";
    Connection con;
    Statement stmt;

    public void dbconn() throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        
        this.con = DriverManager.getConnection(
                         "jdbc:mysql://localhost:3306/bedan_canteen?zeroDateTimeBehavior=CONVERT_TO_NULL",
                         this.dbname,
                         this.dbpass
        );
    }
    
    @Override
    public boolean loginUser(String username, String password) {
        String SQLstmt = "SELECT username, password FROM sellers WHERE username = ?";

        try (PreparedStatement stmt = this.con.prepareStatement(SQLstmt)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String storedPass = rs.getString("password");
                String hashedInput = hashPassword(password);

                if (storedPass.equals(hashedInput)) {
                    System.out.println("Login Successful!");
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Login Failed: Incorrect credentials or user not found.");
        return false;
    }
    public int getStoreIdByUsername(String username) {
        String sql = "SELECT store_id FROM sellers WHERE username = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("store_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    public List<Object[]> getAllProducts(int storeId) {
        List<Object[]> products = new ArrayList<>();
        String sql = "SELECT product_id, product_details, price, inventory_qty FROM products WHERE store_id = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, storeId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("product_id");
                JSONObject details = new JSONObject(rs.getString("product_details"));
                String name = details.optString("Product", "N/A");
                String description = details.optString("Details", "N/A");
                double price = rs.getDouble("price");
                int qty = rs.getInt("inventory_qty");

                products.add(new Object[]{id, name, price, qty, description});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return products;
    }

    
    @Override
    public boolean addProduct(String name, String description, double price, int qty, int storeId) {
        String sql = "INSERT INTO products (store_id, product_details, price, inventory_qty) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            JSONObject details = new JSONObject();
            details.put("Product", name);
            details.put("Details", description);

            stmt.setInt(1, storeId);
            stmt.setString(2, details.toString());
            stmt.setDouble(3, price);
            stmt.setInt(4, qty);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean updateProduct(int productId, String name, String description, double price, int qty) {
        String sql = "UPDATE products SET product_details = ?, price = ?, inventory_qty = ? WHERE product_id = ?";
        JSONObject details = new JSONObject();
        details.put("Product", name);
        details.put("Details", description);

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, details.toString());
            stmt.setDouble(2, price);
            stmt.setInt(3, qty);
            stmt.setInt(4, productId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean deleteProduct(int productId, int storeId) {
        String sql = "DELETE FROM products WHERE product_id = ? AND store_id = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            stmt.setInt(2, storeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public ResultSet getOrderDetailsByNumber(String orderNumber) {
        String sql = "SELECT order_details FROM orders WHERE order_number = ?";
        try {
            PreparedStatement stmt = this.con.prepareStatement(sql);
            stmt.setString(1, orderNumber);
            return stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
public JSONArray getOrderDetailsJSON(String orderNumber) {
    JSONArray items = new JSONArray();
    String sql = "SELECT order_details FROM orders WHERE order_number = ?";

    try (PreparedStatement stmt = this.con.prepareStatement(sql)) {
        stmt.setString(1, orderNumber);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            String json = rs.getString("order_details");
            System.out.println("Raw JSON from database: " + json);

            JSONObject orderDetailsObject = new JSONObject(json);
            items = orderDetailsObject.optJSONArray("items");

            if (items == null) {
                System.err.println("No 'items' array found in JSON for order " + orderNumber);
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return items;
}


    @Override
    public void updateOrderStatus(String orderNumber, String newStatus) {
    String updateSql = "UPDATE orders SET status = ? WHERE order_number = ?";
    String selectSql = "SELECT store_id, seller_id FROM orders WHERE order_number = ?";
    String insertSql = "INSERT INTO transactions (order_number, store_id, seller_id, transaction_datetime, mode_of_payment) VALUES (?, ?, ?, NOW(), ?)";

    try (PreparedStatement updateStmt = this.con.prepareStatement(updateSql)) {
        updateStmt.setString(1, newStatus);
        updateStmt.setString(2, orderNumber);
        updateStmt.executeUpdate();

        if ("Completed".equalsIgnoreCase(newStatus)) {
            int storeId = -1;
            int sellerId = -1;

            try (PreparedStatement selectStmt = this.con.prepareStatement(selectSql)) {
                selectStmt.setString(1, orderNumber);
                ResultSet rs = selectStmt.executeQuery();
                if (rs.next()) {
                    storeId = rs.getInt("store_id");
                    sellerId = rs.getInt("seller_id");
                }
            }

            if (storeId != -1 && sellerId != -1) {
                try (PreparedStatement insertStmt = this.con.prepareStatement(insertSql)) {
                    insertStmt.setString(1, orderNumber);
                    insertStmt.setInt(2, storeId);
                    insertStmt.setInt(3, sellerId);
                    insertStmt.setString(4, "Cash");
                    insertStmt.executeUpdate();
                    System.out.println("Transaction inserted for completed order: " + orderNumber);
                }
            } else {
                System.err.println("Store ID or Seller ID not found for order " + orderNumber);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
  
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();

            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return ""; 
        }
    }

    @Override
    public List<Object[]> getAllOrders(int storeId) {
        List<Object[]> orders = new ArrayList<>();

        String query = """
            SELECT o.order_number, o.order_datetime, o.order_details, o.status
            FROM orders o
            WHERE o.store_id = ?
        """;

        try (PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setInt(1, storeId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String orderNumber = rs.getString("order_number");
                Timestamp orderDate = rs.getTimestamp("order_datetime");
                String orderDetailsJSON = rs.getString("order_details");
                String status = rs.getString("status");

                double total = 0;
                String totalDisplay = "Error";

                if (orderDetailsJSON != null && orderDetailsJSON.startsWith("[")) {
                    try {
                        JSONArray items = new JSONArray(orderDetailsJSON);
                        total = 0;
                        for (int i = 0; i < items.length(); i++) {
                            try {
                                JSONObject item = items.getJSONObject(i);
                                double price = item.optDouble("price", 0);
                                int qty = item.optInt("order_qty", 1);
                                total += price * qty;
                            } catch (JSONException e) {
                                System.err.println("Error reading item from JSON array for order " + orderNumber + ": " + items.getString(i));
                                e.printStackTrace();
                                totalDisplay = "JSON Item Error";
                                total = -1;
                                break;
                            }
                        }
                        if (total >= 0) {
                            totalDisplay = "₱" + total;
                        }
                    } catch (JSONException e) {
                        System.err.println("Error parsing JSON array for order " + orderNumber + ": " + orderDetailsJSON);
                        e.printStackTrace();
                        totalDisplay = "JSON Array Error";
                        total = -1;
                    }
                } else if (orderDetailsJSON != null && orderDetailsJSON.startsWith("{")) {
                    try {
                        JSONObject orderDetailsObject = new JSONObject(orderDetailsJSON);
                        JSONArray items = orderDetailsObject.optJSONArray("items");
                        if (items != null) {
                            total = 0;
                            for (int i = 0; i < items.length(); i++) {
                                try {
                                    JSONObject item = items.getJSONObject(i);
                                    double price = item.optDouble("price", 0);
                                    int qty = item.optInt("quantity", 1); // Note the key "quantity" here
                                    total += price * qty;
                                } catch (JSONException e) {
                                    System.err.println("Error reading item from JSON object for order " + orderNumber + ": " + items.getString(i));
                                    e.printStackTrace();
                                    totalDisplay = "JSON Item Object Error";
                                    total = -1;
                                    break;
                                }
                            }
                            if (total >= 0) {
                                totalDisplay = "₱" + total;
                            }
                        } else {
                            System.err.println("Warning: 'items' array not found in JSON object for order " + orderNumber + ": " + orderDetailsJSON);
                            totalDisplay = "No 'items' Array";
                        }
                    } catch (JSONException e) {
                        System.err.println("Error parsing JSON object for order " + orderNumber + ": " + orderDetailsJSON);
                        e.printStackTrace();
                        totalDisplay = "JSON Object Error";
                        total = -1;
                    }
                } else if (orderDetailsJSON != null) {
                    System.err.println("Warning: order_details for order " + orderNumber + " is not a valid JSON format: " + orderDetailsJSON);
                    totalDisplay = "Invalid JSON Format";
                } else {
                    System.err.println("Warning: order_details is NULL for order " + orderNumber);
                    totalDisplay = "NULL Details";
                }

                orders.add(new Object[]{orderNumber, orderDate, totalDisplay, status});
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }
}
