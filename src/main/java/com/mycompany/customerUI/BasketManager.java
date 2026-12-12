package com.mycompany.customerUI;

import java.util.ArrayList;
import java.util.List;

public class BasketManager {
    private static final List<BasketItem> basketItems = new ArrayList<>();

    public static List<BasketItem> getBasketItems() {
        return basketItems;
    }

    public static void addItem(BasketItem newItem) {
        for (BasketItem item : basketItems) {
            if (item.getName().equals(newItem.getName())) {
                item.setQuantity(item.getQuantity() + newItem.getQuantity());
                return;
            }
        }
        basketItems.add(newItem);
    }

    public static void clear() {
        basketItems.clear();
    }
}
