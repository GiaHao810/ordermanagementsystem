package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public class Product {
    private final String id;
    private String name;
    private BigDecimal price;
    private int stock;
    private ProductStatus productStatus;

    public Product(String id, String name, BigDecimal price, int stock) {
        if(id == null || id.isEmpty() || id.isBlank())
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        if(name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or empty");
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Price cannot be negative or empty");
        if(stock < 0)
            throw new IllegalArgumentException("Stock cannot be negative");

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

    public void changeName(String newName) {
        if(newName == null || newName.isBlank())
            throw new IllegalArgumentException("Name cannot be blank or empty");

        name = newName;
    }

    public void changePrice(BigDecimal newPrice){
        if(newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Price cannot be negative or equal zero");
        price = newPrice;
    }

    public void decreaseStock(int quantity){
        if(!isProductActive())
            throw new IllegalStateException("Product is deactivated");
        if(quantity <= 0)
            throw new IllegalArgumentException("Decrease quantity cannot be less than or equal 0");
        if(quantity > stock)
            throw new IllegalArgumentException("Decrease quantity cannot be greater than the current stock");

        stock -= quantity;
    }

    public void increaseStock(int quantity){
        if(!isProductActive())
            throw new IllegalStateException("Product is deactivated");
        if(quantity <= 0)
            throw new IllegalArgumentException("Increase quantity cannot be less than or equal 0");

        stock += quantity;
    }

    private boolean isProductActive(){
        return productStatus == ProductStatus.ACTIVE;
    }

    public void deactivate(){
        if(productStatus.equals(ProductStatus.INACTIVE))
            throw new IllegalArgumentException(("Product is deactivated"));

        productStatus = ProductStatus.INACTIVE;
    }

    public void activate(){
        if(productStatus.equals(ProductStatus.ACTIVE))
            throw new IllegalArgumentException(("Product is activated"));

        productStatus = ProductStatus.ACTIVE;
    }
}
