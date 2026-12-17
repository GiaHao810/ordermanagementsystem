package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public class Product {
    private final String id;
    private String name;
    private BigDecimal price;
    private int stock;
    private final ProductStatus productStatus;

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
        this.productStatus = ProductStatus.ACTIVE;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", status=" + productStatus +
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

    public ProductStatus getStatus() {
        return productStatus;
    }

    public void setPrice(BigDecimal newPrice){
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Price cannot be negative or empty");
        price = newPrice;
    }

    void decreaseStock(int quantity){
        checkStatus();
        if(quantity <= 0)
            throw new IllegalArgumentException("Decrease quantity cannot be less than or equal 0");
        if(quantity > stock)
            throw new IllegalArgumentException("Decrease quantity cannot be greater than stock");

        stock -= quantity;
    }

    void increaseStock(int quantity){
        checkStatus();
        if(quantity <= 0)
            throw new IllegalArgumentException("Increase quantity cannot be less than or equal 0");

        stock += quantity;
    }

    private void checkStatus(){
        if(productStatus.equals(ProductStatus.INACTIVE))
            throw new IllegalStateException("Product is not active");
    }
}
