package com.project.ordermanagementsystem.entity;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
public class Product {
    private final UUID id;
    private String name;
    private BigDecimal price;
    private int stock;
    private ProductStatus productStatus;

    public Product(String name, BigDecimal price, int stock) {
        if(name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or empty");
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Price cannot be negative or empty");
        if(stock < 0)
            throw new IllegalArgumentException("Stock cannot be negative");

        id = UUID.randomUUID();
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

    public ProductStatus getStatus() {
        return productStatus;
    }

    public void changeName(String newName) {
        ensureProductIsActivated();
        if(newName == null || newName.isBlank())
            throw new IllegalArgumentException("Name cannot be blank or empty");

        name = newName;
    }

    public void changePrice(BigDecimal newPrice){
        ensureProductIsActivated();
        if(newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Price cannot be negative or equal zero");
        price = newPrice;
    }

    public void decreaseStock(int quantity){
        ensureProductIsActivated();
        if(quantity <= 0)
            throw new IllegalArgumentException("Decrease quantity cannot be less than or equal 0");
        if(quantity > stock)
            throw new IllegalArgumentException("Decrease quantity cannot be greater than the current stock");

        stock -= quantity;
    }

    public void increaseStock(int quantity){
        ensureProductIsActivated();
        if(quantity <= 0)
            throw new IllegalArgumentException("Increase quantity cannot be less than or equal 0");

        stock += quantity;
    }

    private void ensureProductIsActivated(){
        if(productStatus != ProductStatus.ACTIVE)
            throw new IllegalStateException("Product is deactivated");
    }

    public void deactivate(){
        ensureProductIsActivated();

        productStatus = ProductStatus.INACTIVE;
    }

    public void activate(){
        if(productStatus.equals(ProductStatus.ACTIVE))
            throw new IllegalArgumentException(("Product is activated"));

        productStatus = ProductStatus.ACTIVE;
    }
}
