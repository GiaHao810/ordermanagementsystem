package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public class OrderItem {
    private Product product;
    private int quantity;
    private BigDecimal unitPriceAtPurchase;

    @Override
    public String toString() {
        return "OrderItem{" +
                "product=" + product +
                "\n quantity=" + quantity +
                "\n unitPriceAtPurchase=" + unitPriceAtPurchase +
                '}';
    }

    public OrderItem(Product product, int quantity) {
        setProduct(product);
        setQuantity(quantity);
        setUnitPriceAtPurchase(product.getPrice());
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPriceAtPurchase() {
        return unitPriceAtPurchase;
    }

    public void setProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be blank");
        }
        this.product = product;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be less than or equal 0");
        }
        this.quantity = quantity;
    }

    public void setUnitPriceAtPurchase(BigDecimal unitPriceAtPurchase) {
        if (unitPriceAtPurchase == null || unitPriceAtPurchase.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Unit price cannot be null");
        }
        this.unitPriceAtPurchase = unitPriceAtPurchase;
    }

    public BigDecimal calculateSubTotal(){
        return getUnitPriceAtPurchase().multiply(
                BigDecimal.valueOf(getQuantity()));
    }

    public void increaseQuantity(int amount) {
        if(amount <= 0) throw new IllegalArgumentException("Quantity cannot be less than 0");

        setQuantity(getQuantity() + amount);
    }
}
