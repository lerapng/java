package com.example.order.app;

import com.example.order.exception.InvalidOrderException;
import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.OrderProcessor;
import com.example.order.storage.OrderStorage;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class OrderRunner<T extends Product> {
    private final OrderProcessor<T> processor;
    private final OrderStorage<T> storage;
    private ExecutorService pool;

    public OrderRunner(OrderProcessor<T> processor, OrderStorage<T> storage) {
        this.processor = processor;
        this.storage = storage;
    }

    public void runAll(List<Order<T>> orders, int threads) throws InterruptedException {
        pool = Executors.newFixedThreadPool(threads);

        orders.forEach(this::submitOrder);

        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.MINUTES);
    }

    private void submitOrder(Order<T> order) {
        pool.submit(() -> {
            try {
                processor.process(order);
                storage.save(order);
            } catch (InvalidOrderException e) {
                System.out.println("Error: " + e.getMessage());
            }
        });
    }
}