package com.example.order.app;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.Order;
import com.example.order.processing.OrderGenerator;
import com.example.order.processing.OrderProcessor;
import com.example.order.storage.OrderStorage;

import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        OrderGenerator generator = new OrderGenerator();

        List<Order<Electronics>> electronicsOrders = generator.electronicsOrders(6);
        List<Order<Clothing>> clothingOrders = generator.clothingOrders(6);

        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>(Electronics.class);
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>(Clothing.class);

        OrderStorage<Electronics> electronicsStorage = new OrderStorage<>();
        OrderStorage<Clothing> clothingStorage = new OrderStorage<>();

        OrderRunner<Electronics> electronicsRunner = new OrderRunner<>(electronicsProcessor, electronicsStorage);
        OrderRunner<Clothing> clothingRunner = new OrderRunner<>(clothingProcessor, clothingStorage);

        System.out.println("Processing electronics");
        electronicsRunner.runAll(electronicsOrders, 3);

        System.out.println("Processing clothing");
        clothingRunner.runAll(clothingOrders, 3);

        System.out.println("Saved orders");
        System.out.println("Electronics: " + electronicsStorage.size());
        System.out.println("Clothing: " + clothingStorage.size());

        System.out.println("Electronics orders with total > 1000");
        electronicsStorage.filter(o -> o.getTotal() > 1000).forEach(System.out::println);

        System.out.println("Clothing orders, size M or L");
        clothingStorage.filter(o -> o.getProduct().getSize().equals("M") || o.getProduct().getSize().equals("L")).forEach(System.out::println);

        System.out.println("Invalid order test");
        List<Order<Electronics>> badOrders = List.of(new Order<>(999, generator.createElectronics(), 0));
        electronicsRunner.runAll(badOrders, 1);
    }
}