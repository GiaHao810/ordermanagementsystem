package com.project.ordermanagementsystem;

import com.project.ordermanagementsystem.entity.Customer;
import com.project.ordermanagementsystem.entity.Order;
import com.project.ordermanagementsystem.entity.OrderItem;
import com.project.ordermanagementsystem.entity.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.ValueSources;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    private Order order;
    private Customer customer;
    private Product product;
    private Product dummyProduct;

    @BeforeEach
    void setUp(){
        customer = new Customer(
                "C001", "Hao", "hao@example.com", "0900000000"
        );

        product = new Product(
                "P001", "Keyboard",
                new BigDecimal("100000"), 100
        );

        dummyProduct = new Product(
                "x","Dummy",
                BigDecimal.ONE, 0
        );

        order = new Order("O001", customer);

        order.addItem(product, 3);
    }
    @Test
    void shouldUpdateQuantityAndPriceWhenAddingExistingProduct() {
        product.setPrice(new BigDecimal("120000"));

        order.addItem(product, 2);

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
    void decreaseSomeQuantity(){
        order.removeQuantity(product, 3);

        assertEquals(2, order.getOrderItems().get(0).getQuantity());
    }

    @Test
    void decreaseAllTheQuantity(){
        order.removeQuantity(product, 5);

        assertEquals(5, order.getOrderItems().get(0).getQuantity());
    }

    @Test
    void unAllowToDecreaseMoreQuantity(){
        assertThrows(
                IllegalArgumentException.class, () -> {
            order.removeQuantity(product, 6);
        });
    }

    @Test
    void unexistProduct(){
        assertThrows(
                IllegalStateException.class, () -> {
                    order.removeQuantity(dummyProduct, 2);
                }
        );
    }

    @Test
    void cantCancelEmptyOrder(){
        order.removeQuantity(product,3);
        assertThrows(
                IllegalStateException.class, () -> {
                    order.place();
                }
        );
    }
}
