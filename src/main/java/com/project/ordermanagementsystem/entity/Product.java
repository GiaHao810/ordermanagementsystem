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

        this.id = id;
        setName(name);
        setPrice(price);
        setStock(stock);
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

    public void setName(String name) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    public void setPrice(BigDecimal price) {
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Price cannot be negative or empty");
        }
        this.price = price;
    }

    public void setStock(int stock) {
        if(stock < 0){
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        this.stock = stock;
    }

    public boolean checkAvailableStock(int quantity){
        if(quantity > 0 && quantity > this.stock){
            return true;
        }

        return false;
    }

    private void decreaseStock(int quantity){}

    private void increaseStock(int quantity){}
}
