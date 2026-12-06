package com.project.ordermanagementsystem;

import com.project.ordermanagementsystem.entity.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class main {
    public static void main(String[] args) {
        Product productA = new Product("A01", "Java Book", BigDecimal.valueOf(100), 20);
        Product productB = new Product("A02", "Java Sock", BigDecimal.valueOf(50), 10);

        Order order = new Order("ORD001", new Customer("C01","Hao","hao@mail.com","099999"), LocalDateTime.now());

        order.addItem(productA, 3);
        order.addItem(productA, 2);

        System.out.println(order.getorderItems().size()); // 1
        System.out.println(order.getorderItems().get(0).getQuantity()); // 5
        System.out.println(order.calculateTotal());


    }
}
