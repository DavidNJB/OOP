package com.mycompany.customerBackend;

import com.mycompany.customerUI.BasketItem;
import java.math.BigDecimal;
import java.sql.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.List;
import java.util.logging.*;

public class Customer implements DBOperations {

    public Connection con;
    public Statement stmt;
    String dbname = "root";
    String dbpass = "admin123";
    private static final Logger logger = Logger.getLogger(Customer.class.getName());

    private int currentOrderNumber;
    private JSONObject currentOrderDetails;

    public void myconn() throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        this.con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bedan_canteen?zeroDateTimeBehavior=CONVERT_TO_NULL",
                this.dbname,
                this.dbpass);
        this.stmt = this.con.createStatement();
    }

    public int generateOrderNumber() {
        int orderNumber;
        boolean isDuplicate;

        do {
            orderNumber = (int)(Math.random() * 9000) + 1000;
            isDuplicate = checkIfOrderNumberExistsInOrders(orderNumber);
        } while (isDuplicate);

        return orderNumber;
    }

    private boolean checkIfOrderNumberExistsInOrders(int orderNumber) {
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        boolean exists = false;

        String query = "SELECT order_number FROM orders WHERE order_number = ?";

        try {
            preparedStatement = this.con.prepareStatement(query);
            preparedStatement.setInt(1, orderNumber);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                exists = true;
            }

        } catch (SQLException e) {
            System.err.println("Error checking if order number exists in orders: " + e.getMessage());

        } finally {

            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    System.err.println("Error closing ResultSet: " + e.getMessage());
                }
            }
            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    System.err.println("Error closing PreparedStatement: " + e.getMessage());
                }
            }
        }

        return exists;
    }

    public void addProductToOrder(String product_details, BigDecimal price, int quantity) {
        if (currentOrderDetails == null) {
            currentOrderDetails = new JSONObject();
        }

        JSONObject productDetailsJson = new JSONObject();
        productDetailsJson.put("product_details", product_details);
        productDetailsJson.put("price", price);
        productDetailsJson.put("quantity", quantity);

        currentOrderDetails.put(product_details, productDetailsJson);
    }

    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;
        if (currentOrderDetails != null) {
            for (String productName : currentOrderDetails.keySet()) {
                JSONObject product = currentOrderDetails.getJSONObject(productName);
                BigDecimal price = product.getBigDecimal("price");
                int quantity = product.getInt("quantity");
                total = total.add(price.multiply(BigDecimal.valueOf(quantity)));
            }
        }
        return total;
    }

    public JSONObject getCurrentOrderDetails() {
        return currentOrderDetails;
    }

    private int getSellerIdByStoreId(int store_id) throws SQLException {
        String sql = "SELECT seller_id FROM sellers WHERE store_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, store_id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("seller_id");
        }
        return -1;
    }

    @Override
    public int insertOrder(int store_id, List<BasketItem> basket, int order_number) {
        Connection conn = null;
        PreparedStatement psOrders = null;

        try {
            conn = this.con;
            conn.setAutoCommit(false);

            int seller_id = getSellerIdByStoreId(store_id);

            if (seller_id == -1) {
                System.out.println("Seller not found for the given store.");
                return -1;
            }

            if (basket.isEmpty()) {
                System.out.println("Basket is empty, no order to insert.");
                return order_number;
            }

            JSONArray orderItemsJsonArray = new JSONArray();
            for (BasketItem item : basket) {
                JSONObject itemJson = new JSONObject();
                itemJson.put("product_details", item.getName());
                itemJson.put("price", item.getPrice());
                itemJson.put("quantity", item.getQuantity());
                orderItemsJsonArray.put(itemJson);
            }

            JSONObject orderDetailsJson = new JSONObject();
            orderDetailsJson.put("items", orderItemsJsonArray);

            String insertOrderSql = "INSERT INTO orders (order_number, order_details, seller_id, store_id, order_datetime) VALUES (?, ?, ?, ?, NOW())";
            psOrders = conn.prepareStatement(insertOrderSql);
            psOrders.setInt(1, order_number);
            psOrders.setString(2, orderDetailsJson.toString());
            psOrders.setInt(3, seller_id);
            psOrders.setInt(4, store_id);
            psOrders.executeUpdate();
            System.out.println("Order " + order_number + " placed successfully in orders table.");

            conn.commit();
            return order_number;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Transaction rolled back.");
                } catch (SQLException ex) {
                    logger.log(Level.SEVERE, "Failed to rollback transaction", ex);
                }
            }
            logger.log(Level.SEVERE, "Error inserting order", e);
            return -1;
        } finally {
            try {
                if (psOrders != null) psOrders.close();
            } catch (SQLException e) {
                logger.log(Level.WARNING, "Error closing PreparedStatement", e);
            }
        }
    }
    
    @Override
    public void readProducts() {
        if (this.currentOrderNumber == 0) {
            System.out.println("No current order number set.");
            return;
        }

        try {
            String query = "SELECT * FROM orders WHERE order_number = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, this.currentOrderNumber);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("Order #: " + rs.getString("order_number") +
                        ", Details: " + rs.getString("order_details") +
                        ", Store ID: " + rs.getInt("store_id") +
                        ", Date: " + rs.getTimestamp("order_datetime"));
            }
            ps.close();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error reading products", e);
        }
    }
}