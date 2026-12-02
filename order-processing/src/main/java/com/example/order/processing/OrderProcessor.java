package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.internal.OrderValidator;

public class OrderProcessor<T extends Product> {
    private final Class<T> type;

    public OrderProcessor(Class<T> type) {
        this.type = type;
    }

    public void process(Order<T> order) {
        OrderValidator.check(order, type);
        System.out.println("[" + Thread.currentThread().getName() + "] processing " + order + ", total = " + order.getTotal());
    }
}
