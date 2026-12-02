package com.example.order.storage;

import com.example.order.model.Order;
import com.example.order.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class OrderStorage<T extends Product> {
    private final List<Order<T>> orders = new ArrayList<>();

    public synchronized void save(Order<T> order) {
        orders.add(order);
    }

    public synchronized List<Order<T>> getAll() {
        return new ArrayList<>(orders);
    }

    public synchronized List<Order<T>> filter(Predicate<Order<T>> condition) {
        return orders.stream().filter(condition).collect(Collectors.toList());
    }

    public synchronized int size() {
        return orders.size();
    }
}