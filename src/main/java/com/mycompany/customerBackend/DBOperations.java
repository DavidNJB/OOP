package com.mycompany.customerBackend;

import com.mycompany.customerUI.BasketItem;
import java.math.BigDecimal;
import java.util.List;

public interface DBOperations {
    public int insertOrder(int store_id, List<BasketItem> basket, int order_number);
    public void readProducts();
}

