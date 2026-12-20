package com.project.ordermanagementsystem.entity;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
public class OrderItem {
    final private ProductSnapshot productSnapshot;
    private int quantity;

    @Override
    public String toString() {
        return "OrderItem{" +
                "\nproduct=" + productSnapshot +
                "\nquantity=" + quantity +
                '}';
    }

    public OrderItem(ProductSnapshot productSnapshot, int quantity) {
        if (productSnapshot == null)
            throw new IllegalArgumentException("Product cannot be blank");

        this.productSnapshot = productSnapshot;
        setQuantity(quantity);
    }

    private void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be less than or equal 0");
        }
        this.quantity = quantity;
    }

    public BigDecimal calculateSubTotal(){
        return productSnapshot.unitPrice().multiply(
                BigDecimal.valueOf(getQuantity()));
    }

    void increaseQuantity(int quantity) {
        if(quantity <= 0) {
            throw new IllegalArgumentException("Increase quantity cannot be less than or equal 0");
        }
        setQuantity(getQuantity() + quantity);
    }

    void decreaseQuantity(int quantity) {
        if(quantity <= 0) {
            throw new IllegalArgumentException("Decrease quantity cannot be less than or equal 0");
        } else if (quantity >= getQuantity()) {
            throw new  IllegalArgumentException("Decrease quantity cannot be greater than or equal the order quantity");
        }
        setQuantity(getQuantity() - quantity);
    }
}
