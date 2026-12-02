package com.example.order.processing.internal;

import com.example.order.exception.InvalidOrderException;
import com.example.order.model.Order;
import com.example.order.model.Product;

public class OrderValidator {

    public static <T extends Product> void check(Order<T> order, Class<T> type) {
        if (order == null) {
            throw new InvalidOrderException("Order is null");
        }

        if (order.getProduct() == null) {
            throw new InvalidOrderException("Order #" + order.getId() + " has no product");
        }

        if (order.getQuantity() <= 0) {
            throw new InvalidOrderException("Order #" + order.getId() + " has wrong quantity");
        }

        if (!type.isInstance(order.getProduct())) {
            throw new InvalidOrderException("Order #" + order.getId() + ": expected " + type.getSimpleName() + " but got " + order.getProduct().getClass().getSimpleName());
        }
    }
}
