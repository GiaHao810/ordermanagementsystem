package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public class Product {
    private String id;
    private String name;
    private BigDecimal price;
    private int stock;
    private Status status;

    public Product(String id, String name, BigDecimal price, int stock, Status status) {
        setId(id);
        setName(name);
        setPrice(price);
        setStock(stock);
        setStatus(status);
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

    public void setId(String id) {
        if(id == null || id.isEmpty()){
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        this.id = id;
    }

    public void setName(String name) {
        if(name == null || name.isEmpty()){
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

        if(stock > this.stock){
            throw new IllegalArgumentException("Stock cannot be greater than the original stock quantity");
        }

        this.stock = stock;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
