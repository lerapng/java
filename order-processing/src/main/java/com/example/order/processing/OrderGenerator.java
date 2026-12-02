package com.example.order.processing;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.Order;
import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;

public class OrderGenerator {
    private static final String[] SIZES = {"XS", "S", "M", "L", "XL"};

    private final Faker faker = new Faker();
    private int counter = 1;

    public Electronics createElectronics() {
        return Electronics.builder()
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 50, 2000))
                .brand(faker.company().name())
                .warrantyMonths(faker.number().numberBetween(6, 37))
                .build();
    }

    public Clothing createClothing() {
        return Clothing.builder()
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 10, 300))
                .size(SIZES[faker.number().numberBetween(0, SIZES.length)])
                .material(faker.commerce().material())
                .build();
    }

    public List<Order<Electronics>> electronicsOrders(int count) {
        List<Order<Electronics>> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(new Order<>(counter++, createElectronics(),
                    faker.number().numberBetween(1, 5)));
        }
        return list;
    }

    public List<Order<Clothing>> clothingOrders(int count) {
        List<Order<Clothing>> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(new Order<>(counter++, createClothing(),
                    faker.number().numberBetween(1, 5)));
        }
        return list;
    }
}