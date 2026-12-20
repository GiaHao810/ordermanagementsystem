package com.project.ordermanagementsystem.entity;

import lombok.Getter;

import java.util.UUID;

@Getter
public class CartItem {
    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if(product == null)
            throw new IllegalArgumentException("Product cannot be null");
        if(product.getStatus().equals(ProductStatus.INACTIVE))
            throw new IllegalStateException("Product status is deactivated");

        this.product = product;
        setQuantity(quantity);
    }

    private void setQuantity(int quantity) {
        if(quantity <= 0)
            throw new IllegalArgumentException("New quantity cannot be negative or equal zero");
        this.quantity = quantity;
    }

    void decreaseQuantity(int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("Decrease quantity cannot be negative or equal zero");
        if (quantity >= this.quantity)
            throw new IllegalStateException("Decrease quantity cannot be equal or greater than current quantity");

        setQuantity(getQuantity() - quantity);
    }

    void increaseQuantity(int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("Increase quantity cannot be negative or equal zero");
        setQuantity(getQuantity() + quantity);
    }
}
