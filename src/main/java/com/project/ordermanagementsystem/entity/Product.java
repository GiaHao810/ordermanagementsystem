package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public class Product {
    private final String id;
    private String name;
    private BigDecimal price;
    private int stock;
    private final Status status;

    public Product(String id, String name, BigDecimal price, int stock) {
        if(id == null || id.isEmpty())
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        if(name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or empty");
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Price cannot be negative or empty");

        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.status = Status.ACTIVE;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", status=" + status +
                '}';
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public Status getStatus() {
        return status;
    }

    public void setPrice(BigDecimal newPrice){
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Price cannot be negative or empty");
        price = newPrice;
    }

    private void decreaseStock(int quantity){
        if(quantity <= 0)
            throw new IllegalArgumentException("Decrease quantity cannot be less than or equal 0");
        if(quantity > stock)
            throw new IllegalArgumentException("Decrease quantity cannot be greater than stock");

        stock -= quantity;
    }

    private void increaseStock(int quantity){
        if(quantity <= 0)
            throw new IllegalArgumentException("Increase quantity cannot be less than or equal 0");

        stock += quantity;
    }
}
