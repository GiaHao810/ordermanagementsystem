package com.project.ordermanagementsystem;

import com.project.ordermanagementsystem.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    private Order order;
    private Customer customer;
    private Product product;
    private Product dummyProduct;

    @BeforeEach
    void setUp() {
        customer = new Customer(
                "C001", "Hao", "hao@example.com", "0900000000"
        );

        product = new Product(
                "P001", "Keyboard",
                new BigDecimal("100000"), 100
        );

        dummyProduct = new Product(
                "x", "Dummy",
                BigDecimal.ONE, 0
        );

        order = new Order("O001", customer);

        order.addItem(product, 3);
    }

//    @Test
//    @DisplayName("Them Product da ton tai va cap nhat gia")
//    void shouldUpdateQuantityAndPriceWhenAddingExistingProduct() {
//        product.changePrice(new BigDecimal("120000"));
//
//        order.addItem(product, 2);
//
//        OrderItem item = order.getOrderItems().get(0);
//
//        assertEquals(5, item.getQuantity());
//
//        assertEquals(
//                new BigDecimal("120000"),
//                item.getUnitPrice()
//        );
//
//        assertEquals(
//                new BigDecimal("600000"),
//                order.calculateTotal()
//        );
//    }

    @Test
    @DisplayName("Giam mot phan so luong")
    void decreaseSomeQuantity() {
        order.removeQuantity(product, 2);

        assertEquals(1, order.getOrderItems().get(0).getQuantity());
    }

    @Test
    @DisplayName("Giam het so luong va xoa OrderItem")
    void decreaseAllTheQuantity() {
        order.removeQuantity(product, 3);

        assertTrue(order.getOrderItems().isEmpty());
        assertEquals(BigDecimal.ZERO, order.calculateTotal());
    }

    @Test
    @DisplayName("Tu choi giam qua so luong hien co")
    void unAllowToDecreaseMoreQuantity() {
        assertThrows(
                IllegalArgumentException.class, () -> {
                    order.removeQuantity(product, 6);
                });
    }

    @Test
    @DisplayName("Tu choi xoa Product khong ton tai")
    void unexistProduct() {
        assertThrows(
                IllegalStateException.class, () -> {
                    order.removeQuantity(dummyProduct, 2);
                }
        );
    }

    @Test
    @DisplayName("Should not cancel an empty order")
    void cantCancelEmptyOrder() {
        order.removeQuantity(product, 3);
        assertThrows(
                IllegalStateException.class, () -> {
                    order.cancel();
                }
        );
    }

    @Test
    @DisplayName("Order duoc tao voi trang thai NEW")
    void shouldCreateNewEmptyOr() {
        Order newOrder = new Order("O002", customer);

        assertEquals(OrderStatus.NEW, newOrder.getStatus());
        assertTrue(newOrder.getOrderItems().isEmpty());
        assertEquals(BigDecimal.ZERO, newOrder.calculateTotal());
    }

    @Test
    @DisplayName("Order Constructor reject null Customer")
    void shouldRejectNullCustomer() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Order("O003", null);
        });
    }

    @Test
    @DisplayName("Should not place an empty order")
    void shouldNotPlaceEmptyOrder() {
        order.removeQuantity(product, 3);

        assertThrows(IllegalStateException.class, () -> {
            order.place();
        });
    }

    @Test
    @DisplayName("Successfully place an order when it do have OrderItem")
    void placeSuccessfullyPlaceOrder() {
        order.place();
        assertEquals(OrderStatus.PLACED, order.getStatus());
    }

    @Test
    @DisplayName("Cannot add OrderItem after placed")
    void cannotAddOrderItemAfterPlaced() {
        order.place();
        assertThrows(IllegalStateException.class, () -> {
            order.addItem(product, 3);
        });
    }

    @Test
    @DisplayName("Success cancel when the OrderStatus is NEW")
    void cancelOrderStatusIsNew() {
        order.cancel();
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    @DisplayName("Cannot cancel two time")
    void cannotCancelTwoTime() {
        order.cancel();
        assertThrows(IllegalStateException.class, () -> {
            order.cancel();
        });
    }

    @Test
    @DisplayName("Cannot cancel a placed order")
    void cannotCancelAPlacedOrder() {
        order.place();
        assertThrows(IllegalStateException.class, () -> {
            order.cancel();
        });
    }

    @Test
    @DisplayName("Product in placed order shouldn't change when the current Product update")
    void cannotChangeProductInPlacedOrder() {
        String originalProductName = order.getOrderItems().get(0).getProductSnapshot().name();
        BigDecimal originalProductUnitPrice = order.getOrderItems().get(0).getProductSnapshot().unitPrice();

        order.place();

        product.changePrice(BigDecimal.valueOf(200000));

        assertAll("Product price and name shouldn't be changed.",
                () -> assertEquals(originalProductUnitPrice, order.getOrderItems().get(0).getProductSnapshot().unitPrice()),
                () -> assertEquals(originalProductName, order.getOrderItems().get(0).getProductSnapshot().name())
        );
    }
}