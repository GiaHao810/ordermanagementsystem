package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public class OrderItem {
    final private Product product;
    private int quantity;
    private BigDecimal unitPrice;

    @Override
    public String toString() {
        return "OrderItem{" +
                "\nproduct=" + product +
                "\nquantity=" + quantity +
                "\nunitPrice=" + unitPrice +
                '}';
    }

    public OrderItem(Product product, int quantity) {
        if (product == null)
            throw new IllegalArgumentException("Product cannot be blank");

        this.product = product;

        setQuantity(quantity);
        setUnitPrice(product.getPrice());
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    private void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be less than or equal 0");
        }
        this.quantity = quantity;
    }

    private void setUnitPrice(BigDecimal unitPrice) {
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Unit price cannot be null");
        }
        this.unitPrice = unitPrice;
    }

    public BigDecimal calculateSubTotal(){
        return getUnitPrice().multiply(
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

    void updateUnitPrice(BigDecimal newUnitPrice) {
        setUnitPrice(newUnitPrice);
    }
}
