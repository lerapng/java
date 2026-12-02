package com.example.order.model;

import lombok.Getter;

@Getter
public class Order<T extends Product> {
    private final int id;
    private final T product;
    private final int quantity;

    public Order(int id, T product, int quantity) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "Order #" + id + " [" + product + ", qty=" + quantity + "]";
    }
}
