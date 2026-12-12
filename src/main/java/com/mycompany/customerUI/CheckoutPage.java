package com.mycompany.customerUI;

import com.mycompany.customerBackend.Customer;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.util.*;
import javax.swing.*;

public class CheckoutPage extends javax.swing.JFrame {

    private int store_id;
    private Menu menu;
    private List<String> basketItems;
    private List<JLabel> itemLabels;
    private Map<String, Integer> itemQuantities;
    private String storeName;
    private Customer customer;
    private List<BasketItem> basket;
    
    public CheckoutPage(Menu menu, int store_id, List<String> basketItems, String storeName, Customer customer) {
        initComponents();

        this.menu = menu;
        this.customer = customer;
        this.store_id = store_id;
        this.storeName = storeName;

        this.basket = BasketManager.getBasketItems();

        if (basketItems != null) {
            for (String itemStr : basketItems) {
                System.out.println("Parsing: " + itemStr);
                String[] parts = itemStr.split(" x");
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    String[] priceParts = parts[1].split(" - ");
                    if (priceParts.length == 2) {
                        try {
                            int quantity = Integer.parseInt(priceParts[0].trim());
                            String priceStr = priceParts[1].replaceAll("[^\\d.]", "").trim(); // Remove any invalid characters

                            if (priceStr.isEmpty()) {
                                System.err.println("Price is empty for item: " + itemStr);
                                continue;
                            }

                            try {
                                double price = Double.parseDouble(priceStr); 
                                basket.add(new BasketItem(name, quantity, price));
                                //System.out.println("Parsed item: " + name + " x" + quantity + " = ₱" + price);
                            } catch (NumberFormatException e) {
                                //System.err.println("Failed to parse price: " + priceStr + " for item: " + itemStr);
                            }

                        } catch (NumberFormatException e) {
                            System.err.println("Failed to parse quantity: " + itemStr + " - Error: " + e.getMessage());
                        }
                    } else {
                        System.err.println("Invalid format for price section: " + itemStr);
                    }
                }
            }
        }

        this.itemLabels = new ArrayList<>();
        this.itemQuantities = new HashMap<>();
        for (BasketItem item : this.basket) {
            itemQuantities.put(item.getName(), item.getQuantity());
        }

        if (store_id == 2) {
            lb_title.setFont(new java.awt.Font("Georgia", java.awt.Font.BOLD, 23));
        }

        lb_title.setText(storeName);
        lb_totalamount.setText("₱ " + calculateTotal());

        updateBasketDisplay();
    }

private void updateBasketDisplay() {
    jPanel2.removeAll();
    jPanel2.setLayout(null);

    JLabel orderLabel = new JLabel("Order");
    orderLabel.setBounds(150, 10, 300, 25);
    orderLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
    jPanel2.add(orderLabel);

    int yPosition = 40;

    for (BasketItem item : basket) {
        createItemDisplay(item, yPosition);
        yPosition += 50;
    }

    setupActionButtons();

    int preferredHeight = yPosition + 100;
    jPanel2.setPreferredSize(new Dimension(jPanel2.getWidth(), preferredHeight));

    lb_totalamount.setText("₱ " + calculateTotal());

    jPanel2.revalidate();
    jPanel2.repaint();
}


private void createItemDisplay(BasketItem item, int yPosition) {
    JLabel itemLabel = new JLabel(formatItemText(item.getName()));
    itemLabel.setBounds(20, yPosition, 140, 40);
    itemLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
    jPanel2.add(itemLabel);

    JLabel qtyLabel = new JLabel(String.valueOf(item.getQuantity()));
    qtyLabel.setBounds(200, yPosition + 5, 60, 25);
    qtyLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    jPanel2.add(qtyLabel);

    createControlButtons(item, yPosition);
}

private String formatItemText(String itemName) {
    return "<html><body style='width:80px'>" + itemName + "</body></html>";
}

private void createControlButtons(BasketItem item, int yPosition) {
    JButton plusBtn = createButton("+", 220, yPosition + 5, e -> {
        if (item.getQuantity() < 10) {
            item.setQuantity(item.getQuantity() + 1);
            updateBasketDisplay();
        }
    });
    jPanel2.add(plusBtn);

    JButton minusBtn = createButton("−", 150, yPosition + 5, e -> {
        if (item.getQuantity() > 1) {
            item.setQuantity(item.getQuantity() - 1);
            updateBasketDisplay();
        }
    });
    jPanel2.add(minusBtn);

    JButton removeButton = new JButton("Remove");
    removeButton.setBounds(260, yPosition + 5, 75, 25);
    removeButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    removeButton.addActionListener(e -> {
        basket.remove(item);
        updateBasketDisplay();
    });
    jPanel2.add(removeButton);
}


private JButton createButton(String text, int x, int y, ActionListener action) {
    JButton button = new JButton(text);
    button.setBounds(x, y, 40, 25);
    button.addActionListener(action);
    return button;
}

private void setupActionButtons() {
    bt_back.setBounds(20, 10, 60, 30);
    jPanel2.add(bt_back);
    
    bt_cancel.setBounds(20, 400, 146, 30);
    jPanel2.add(bt_cancel);
    
    bt_place.setBounds(170, 400, 145, 30);
    jPanel2.add(bt_place);
    
    lb_total.setBounds(25, 350, 100, 25);
    jPanel2.add(lb_total);
    
    lb_totalamount.setBounds(250, 350, 150, 25);
    jPanel2.add(lb_totalamount);
}


    private double calculateTotal() {
    double total = 0.0;
    for (BasketItem item : basket) {
        total += item.getPrice() * item.getQuantity();
    }
    return total;
}  

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lb_title = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        bt_cancel = new javax.swing.JButton();
        bt_place = new javax.swing.JButton();
        bt_back = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lb_total = new javax.swing.JLabel();
        lb_totalamount = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 0, 0));

        lb_title.setFont(new java.awt.Font("Georgia", 1, 36)); // NOI18N
        lb_title.setForeground(new java.awt.Color(255, 255, 255));
        lb_title.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_title.setText("Belgian Waffle");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lb_title, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lb_title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

        bt_place.setBackground(new java.awt.Color(204, 0, 0));
        bt_place.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        bt_place.setForeground(new java.awt.Color(255, 255, 255));
        bt_place.setText("Place Order");
        bt_place.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_placeActionPerformed(evt);
            }
        });

        bt_back.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_back.setText("BACK");
        bt_back.setToolTipText("");
        bt_back.setBorder(null);
        bt_back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_backActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Georgia", 1, 18)); // NOI18N
        jLabel3.setText("Orders");

        jLabel2.setText("____________________________________________________________");

        lb_total.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lb_total.setText("Total: ");

        lb_totalamount.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lb_totalamount.setText("P");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(bt_cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(bt_place, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(bt_back, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(59, 59, 59)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(17, 17, 17))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lb_total, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lb_totalamount, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bt_back, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(309, 309, 309)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lb_total)
                    .addComponent(lb_totalamount))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bt_cancel)
                    .addComponent(bt_place))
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

    private void bt_backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_backActionPerformed

        this.menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_bt_backActionPerformed

    private void bt_cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_cancelActionPerformed
        this.dispose();
    }//GEN-LAST:event_bt_cancelActionPerformed

    private void bt_placeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_placeActionPerformed
   
        try {
        Customer db = new Customer();
        db.myconn();

        int orderNumber = db.generateOrderNumber();
        System.out.println("Generated Order Number: " + orderNumber);

        db.insertOrder(store_id, basket, orderNumber);
          
        new TY(orderNumber).setVisible(true);
        this.dispose();

        } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error placing order: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
        }
    }//GEN-LAST:event_bt_placeActionPerformed
    
    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(CheckoutPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CheckoutPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CheckoutPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CheckoutPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new CheckoutPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_back;
    private javax.swing.JButton bt_cancel;
    private javax.swing.JButton bt_place;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lb_title;
    private javax.swing.JLabel lb_total;
    private javax.swing.JLabel lb_totalamount;
    // End of variables declaration//GEN-END:variables
}
