package com.mycompany.customerUI;

import com.mycompany.customerBackend.Customer;
import static com.mysql.cj.conf.PropertyKey.logger;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;
import java.sql.*;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;
import org.json.JSONException;

public class Menu extends javax.swing.JFrame {
    
    private int store_id;
    private List<String> basketItems = new ArrayList<>();
    private String[] productDescriptions = new String[5];
    private Map<String, Double> prices;
    private Customer customer;
     private JPanel menuPanel;
    
    public Menu(int store_id, Customer customer) throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        Customer db = new Customer();
        db.myconn();
        
        this.store_id = store_id;
        this.customer = customer;
        
        prices = new HashMap<>();

        menuPanel = new JPanel();
        menuPanel.setBackground(new java.awt.Color(255, 255, 255));
        menuPanel.setLayout(new GridLayout(0, 2, 5, 5));
        
        JScrollPane scrollPane = new JScrollPane(menuPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        initComponents();
        
        jPanel2.setLayout(new java.awt.BorderLayout());
        jPanel2.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(bt_cancel);
        buttonPanel.add(bt_basket);
        jPanel2.add(buttonPanel, BorderLayout.SOUTH);
            
        if (store_id == 2) {
            lb_title.setFont(new java.awt.Font("Georgia", java.awt.Font.BOLD, 23));
        }
        
        loadMenu(menuPanel, store_id);
        
        this.revalidate();
    this.repaint();
    }
    
    public void loadMenu(JPanel menuPanel, int store_id) {
        
    try {
        Customer db = new Customer ();
        db.myconn();

        String storeQuery = "SELECT store_name FROM store WHERE store_id = ?";
        PreparedStatement psStore = db.con.prepareStatement(storeQuery);
        psStore.setInt(1, store_id);
        ResultSet rsStore = psStore.executeQuery();
        
        if (rsStore.next()) {
            lb_title.setText(rsStore.getString("store_name"));
        }
        
         String productQuery = "SELECT product_details, price FROM products WHERE store_id = ? AND inventory_qty > 5";
         PreparedStatement psProduct = db.con.prepareStatement(productQuery);
         psProduct.setInt(1, store_id);
         ResultSet rsProduct = psProduct.executeQuery();

        menuPanel.setLayout(new GridLayout(0, 2, 2, 1));

        while (rsProduct.next()) {
            String json = rsProduct.getString("product_details");
            double price = rsProduct.getDouble("price");
            
            JSONObject obj = new JSONObject(json);
            String name = obj.getString("Product");
            
            System.out.println("Product Name: " + name + ", Price: " + price);           

            JButton foodButton = new JButton(name + " - ₱" + price);
            foodButton.setPreferredSize(new java.awt.Dimension(150, 40));
            foodButton.setMaximumSize(new java.awt.Dimension(150, 40));
            foodButton.setMinimumSize(new java.awt.Dimension(100, 30));
            
            foodButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton sourceButton = (JButton) e.getSource();
                    String buttonText = sourceButton.getText();

                    String productName = "";
                    String priceText = "";
                    String[] parts = buttonText.split(" - ₱");
                    if (parts.length == 2) {
                        productName = parts[0].trim();
                        priceText = "₱" + parts[1].trim();
                    } else {

                        System.err.println("Unexpected button text format: " + buttonText);
                        return;
                    }

                    navigateToAddOrderPage(sourceButton, new JLabel(priceText), "");
                }
            });

            menuPanel.add(foodButton);
        }

        menuPanel.revalidate();
        menuPanel.repaint();
        
    } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | SQLException | JSONException e) {
        System.out.println( "Error loading menu items: " + e.getMessage());
    }
}
    
public double getPrice(String item) {
        return prices.getOrDefault(item, 0.0);
    }

private void navigateToAddOrderPage(JButton foodButton, JLabel priceLabel, String productDescription) {
    String food = foodButton.getText().replaceAll("<html><center>(.*?)</center></html>", "$1"); 
    String totalpriceText = priceLabel.getText();

    double totalprice = 0.0;
    try {
        totalprice = Double.parseDouble(totalpriceText.replace("₱", "").trim());
    } catch (NumberFormatException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Invalid price format: " + totalpriceText, "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String storeName = lb_title.getText();
    int quantity = 1;

    basketItems.add(food + " - ₱" + String.format("%.2f", totalprice));

    AddOrderPage orderPage = new AddOrderPage(this, store_id, food, "₱" + String.format("%.2f", totalprice), productDescription, storeName, quantity, customer);
    orderPage.setVisible(true);
    this.dispose();
}

    public List<String> getBasketItems() {
        return basketItems;
}
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lb_title = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lb_price1 = new javax.swing.JLabel();
        lb_price2 = new javax.swing.JLabel();
        lb_price3 = new javax.swing.JLabel();
        lb_price5 = new javax.swing.JLabel();
        bt_cancel = new javax.swing.JButton();
        lb_price4 = new javax.swing.JLabel();
        bt_basket = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 0, 0));

        lb_title.setFont(new java.awt.Font("Georgia", 1, 36)); // NOI18N
        lb_title.setForeground(new java.awt.Color(255, 255, 255));
        lb_title.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lb_title, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lb_title, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        bt_cancel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        bt_cancel.setText("Cancel Order");
        bt_cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_cancelActionPerformed(evt);
            }
        });

        bt_basket.setBackground(new java.awt.Color(204, 0, 0));
        bt_basket.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        bt_basket.setForeground(new java.awt.Color(255, 255, 255));
        bt_basket.setText("Basket");
        bt_basket.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_basketActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addComponent(lb_price1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lb_price2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(lb_price3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lb_price4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(bt_cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(bt_basket, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lb_price5, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(145, 145, 145))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(141, 141, 141)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lb_price1)
                    .addComponent(lb_price2))
                .addGap(121, 121, 121)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lb_price3)
                    .addComponent(lb_price4))
                .addGap(118, 118, 118)
                .addComponent(lb_price5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 85, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bt_cancel)
                    .addComponent(bt_basket))
                .addGap(37, 37, 37))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_cancelActionPerformed
        this.dispose();
    }//GEN-LAST:event_bt_cancelActionPerformed

    private void bt_basketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_basketActionPerformed

        String storeName = lb_title.getText();
        
        List<String> basketItems = this.getBasketItems();

        CheckoutPage checkOut = new CheckoutPage(this, store_id, basketItems, storeName, customer);
        checkOut.setVisible(true);

        this.dispose();    
    }//GEN-LAST:event_bt_basketActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_basket;
    private javax.swing.JButton bt_cancel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lb_price1;
    private javax.swing.JLabel lb_price2;
    private javax.swing.JLabel lb_price3;
    private javax.swing.JLabel lb_price4;
    private javax.swing.JLabel lb_price5;
    private javax.swing.JLabel lb_title;
    // End of variables declaration//GEN-END:variables
}
