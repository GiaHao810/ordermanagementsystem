package com.project.ordermanagementsystem;

import com.project.ordermanagementsystem.entity.Customer;
import com.project.ordermanagementsystem.entity.Order;
import com.project.ordermanagementsystem.entity.OrderItem;
import com.project.ordermanagementsystem.entity.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderTest {
    @Test
    void shouldUpdateQuantityAndPriceWhenAddingExistingProduct() {

        Customer customer = new Customer(
                "C001", "Hao", "hao@example.com", "0900000000"
        );

        Product product = new Product(
                "P001", "Keyboard",
                new BigDecimal("100000"), 100
        );

        Order order = new Order("O001", customer);

        order.addItem(product, 2);

        product.setPrice(new BigDecimal("120000"));

        order.addItem(product, 3);

        OrderItem item = order.getOrderItems().get(0);

        assertEquals(5, item.getQuantity());

        assertEquals(
                new BigDecimal("120000"),
                item.getUnitPrice()
        );

        assertEquals(
                new BigDecimal("600000"),
                order.calculateTotal()
        );
    }

    @Test
    @DisplayName("Hello")
    void checkOrderOperation(){
        Product productA = new Product("A01", "Java Book", BigDecimal.valueOf(100), 20);
        Product productB = new Product("A02", "Java Sock", BigDecimal.valueOf(50), 10);

        Customer customerA = new Customer("C01","Hao","hao@mail.com","099999");

        BigDecimal actualAmount = BigDecimal.ONE;
        BigDecimal expectedAmount = BigDecimal.ONE;
        assertEquals(expectedAmount,actualAmount.compareTo(expectedAmount));
    }
}
