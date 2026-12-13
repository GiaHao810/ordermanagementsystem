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

        Customer customerA = new Customer("C01","Hao","hao@mail.com","099999");

        Order order = new Order("ORD001", customerA);

        order.addItem(productA, 3);
        order.addItem(productB, 2);

        System.out.println(order.getorderItems());

        OrderItem item = order.getorderItems().get(0);

        item.increaseQuantity(10);
        item.updateUnitPrice(new BigDecimal("500000"));

        System.out.println(order.getorderItems());
    }
}
