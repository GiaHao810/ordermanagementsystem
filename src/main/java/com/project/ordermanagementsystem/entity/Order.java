package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private String orderid;
    private Customer customer;
    private List<OrderItem> orderItems;
    private LocalDateTime date;
    private OrderStatus status;

    @Override
    public String toString() {
        return "Order{" +
                "orderid='" + orderid + '\'' +
                "\n customer=" + customer.toString() +
                "\n orderItems=" + orderItems.toString() +
                "\n date=" + date +
                "\n status=" + status +
                '}';
    }

    public Order(String orderid, Customer customer, List<OrderItem> orderItems, LocalDateTime date) {
        this.orderid = orderid;
        this.customer = customer;
        this.orderItems = orderItems;
        this.date = date;
        this.status = OrderStatus.PLACING;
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

    public LocalDateTime getDate() {
        return date;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setOrderid(String orderid) {
        if(orderid==null)
            throw new IllegalArgumentException("Orderid cannot be null");
        this.orderid = orderid;
    }

    public void setCustomer(Customer customer) {
        if(customer==null)
            throw new IllegalArgumentException("Customer cannot be null");
        this.customer = customer;
    }

    public void setorderItems(List<OrderItem> orderItems) {
        if(orderItems==null)
            throw new IllegalArgumentException("orderItems cannot be null");
        this.orderItems = orderItems;
    }

    public void setDate(LocalDateTime date) {
        if(date==null){
            throw new IllegalArgumentException("Date cannot be null or before now");
        }
        this.date = date;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public BigDecimal calculateTotal() {
        return BigDecimal.ZERO;
    }
}
