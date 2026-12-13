package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public class OrderItem {
    private Product product;
    private int quantity;
    private BigDecimal unitPrice;

    @Override
    public String toString() {
        return "OrderItem{" +
                "product=" + product +
                "\n quantity=" + quantity +
                "\n unitPriceAtPurchase=" + unitPrice +
                '}';
    }

    public OrderItem(Product product, int quantity) {
        setProduct(product);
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

    private void setProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be blank");
        }
        this.product = product;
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

    private BigDecimal calculateSubTotal(){
        return getUnitPrice().multiply(
                BigDecimal.valueOf(getQuantity()));
    }

    public void increaseQuantity(int amount) {
        if(amount <= 0) throw new IllegalArgumentException("Quantity cannot be less than 0");

        setQuantity(getQuantity() + amount);
    }

    private boolean checkDuplicateProduct(Product product) {
        if(product == null) throw new IllegalArgumentException("OrderItem cannot be null");

        if(product == this.getProduct()) return true;

        return false;
    }

    private void updateUnitPrice(BigDecimal newUnitPrice) {
        setUnitPrice(newUnitPrice);
    }
}
