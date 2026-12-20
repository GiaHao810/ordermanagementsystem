package com.project.ordermanagementsystem.entity;

import lombok.Getter;

import java.util.UUID;

@Getter
public class CartItem {
    private final UUID id;
    private final Product product;
    private int quantity;

    public CartItem(UUID id, Product product, int quantity) {
        if(id == null)
            throw new IllegalStateException("CartItem ID cannot be null or blank");
        if(product == null)
            throw new IllegalArgumentException("Product cannot be null");
        if(product.getStatus().equals(ProductStatus.INACTIVE))
            throw new IllegalStateException("Product status is deactivated");

        this.product = product;
        this.id = id;
        setQuantity(quantity);
    }

    private void setQuantity(int quantity) {
        if(quantity <= 0)
            throw new IllegalArgumentException("New quantity cannot be negative or equal zero");
        this.quantity = quantity;
    }

    void decreaseQuantity(int quantity) {
        if (quantity >= this.quantity)
            throw new IllegalStateException("Decrease quantity cannot be zero or negative");
        if (quantity <= 0)
            throw new IllegalArgumentException("Decrease quantity cannot be negative or equal zero");
        setQuantity(getQuantity() - quantity);
    }

    void increaseQuantity(int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("Increase quantity cannot be negative or equal zero");
        setQuantity(getQuantity() + quantity);
    }
}
