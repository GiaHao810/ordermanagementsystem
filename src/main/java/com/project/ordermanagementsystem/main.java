package com.project.ordermanagementsystem;

import com.project.ordermanagementsystem.entity.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>(List.of(
                new Product("A01", "Java Book", BigDecimal.valueOf(100000), 20),
                new Product("A02", "Java Sock", BigDecimal.valueOf(50000), 10)
        ));

        List<OrderItem> orderItems = new ArrayList<>();

        for (Product product : products) {
            OrderItem orderItem = new OrderItem(product, 10);

            if(product.checkStock(orderItem.getQuantity())) orderItems.add(orderItem);
        }

        Order orderA = new Order(
                "ORDER01",
                new Customer("A1","Hao","alex@mail.com","123456"),
                orderItems,
                LocalDateTime.now()
        );


        System.out.println(orderA.toString() + "\n");


        System.out.println(
                products.toString()
        );
    }
}
