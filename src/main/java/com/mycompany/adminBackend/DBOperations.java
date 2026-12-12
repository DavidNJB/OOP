/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.adminBackend;

import java.sql.ResultSet;
import java.util.List;

public interface DBOperations {
    boolean loginUser(String username, String password);
    
    List<Object[]> getAllOrders(int storeId);
    ResultSet getOrderDetailsByNumber(String orderNumber); //returns raw database results
    
    boolean addProduct(String name, String description, double price, int qty, int storeId);
    boolean updateProduct(int productId, String name, String description, double price, int qty);
    boolean deleteProduct(int productId, int storeId);
    void updateOrderStatus(String orderNumber, String newStatus);
    
    org.json.JSONArray getOrderDetailsJSON(String orderNumber); //returns parsed JSONarray
}
