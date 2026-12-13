package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {
    private String orderid;
    private Customer customer;
    private List<OrderItem> orderItems;
    private LocalDateTime createdAt;
    private OrderStatus status;

    @Override
    public String toString() {
        return "Order{" +
                "orderid='" + orderid + '\'' +
                "\n customer=" + customer.toString() +
                "\n orderItems=" + orderItems.toString() +
                "\n date=" + createdAt +
                "\n status=" + status +
                '}';
    }

    public Order(String orderid, Customer customer) {
        setOrderid(orderid);
        setCustomer(customer);
        this.orderItems = new ArrayList<>();
        setCreatedAt(LocalDateTime.now());
        setStatus(OrderStatus.NEW);
    }

    public String getOrderid() {
        return orderid;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getorderItems() {
        return List.copyOf(orderItems);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    private void setOrderid(String orderid) {
        if(orderid==null)
            throw new IllegalArgumentException("Orderid cannot be null");
        this.orderid = orderid;
    }

    private void setCustomer(Customer customer) {
        if(customer==null)
            throw new IllegalArgumentException("Customer cannot be null");
        this.customer = customer;
    }

    private void setCreatedAt(LocalDateTime createdAt) {
        if(createdAt ==null){
            throw new IllegalArgumentException("Date cannot be null or before now");
        }
        this.createdAt = createdAt;
    }

    protected void setStatus(OrderStatus status) {
        this.status = status;
    }

    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem orderItem : orderItems) {
            total = total.add(orderItem.calculateSubTotal());
        }
        return total;
    }

    public void addItem(Product product, int quantity) {

        if(product==null) {
            throw new IllegalArgumentException("Product cannot be null or negative");
        }

        if(quantity<=0) {
            throw new IllegalStateException("Quantity cannot be negative or zero");
        }

        if(this.getStatus() != OrderStatus.NEW) {
            throw new IllegalArgumentException("This order is confirmed");
        }

        OrderItem existingItem = findItemByProductId(product.getId());

        if (existingItem != null) {
            existingItem.increaseQuantity(quantity);
            existingItem.updateUnitPrice(product.getPrice());
        } else {
            orderItems.add(new OrderItem(product, quantity));
        }
    }

    private OrderItem findItemByProductId(String productId) {
        for (OrderItem item : orderItems) {
            if (Objects.equals(
                    item.getProduct().getId(), productId)) {
                return item;
            }
        }

        return null;
    }

    public void place() {
        if (status != OrderStatus.NEW) {
            throw new IllegalStateException("Order cannot be placed");
        }

        if (orderItems.isEmpty()) {
            throw new IllegalStateException(
                    "Cannot place an empty order"
            );
        }

        status = OrderStatus.PLACED;
    }
}
