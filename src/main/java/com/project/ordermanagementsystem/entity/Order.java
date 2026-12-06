package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private String orderid;
    private Customer customer;
    private List<OrderItem> orderItems;
    private BigDecimal total;
    private LocalDateTime date;
    private OrderStatus status;

    public Order(String orderid, Customer customer, List<OrderItem> orderItems, BigDecimal total, LocalDateTime date, OrderStatus status) {
        this.orderid = orderid;
        this.customer = customer;
        this.orderItems = orderItems;
        this.total = total;
        this.date = date;
        this.status = status;
    }

    public String getOrderid() {
        return orderid;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getorderItems() {
        return orderItems;
    }

    public BigDecimal getTotal() {
        return total;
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

    public void setTotal(BigDecimal total) {
        if(total.compareTo(BigDecimal.ZERO)<0)
            throw new IllegalArgumentException("Total cannot be negative");
        this.total = total;
    }

    public void setDate(LocalDateTime date) {
        if(date==null || date.isBefore(LocalDateTime.now())){
            throw new IllegalArgumentException("Date cannot be null or before now");
        }
        this.date = date;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public BigDecimal calculateTotal() {
        BigDecimal temp = BigDecimal.ZERO;

        for(OrderItem orderItem : orderItems) {
            temp += orderItem.calculateSubTotal();
        }
    }
}
