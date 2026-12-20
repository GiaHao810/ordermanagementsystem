package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {
    private final String orderId;
    private final Customer customer;
    private final List<OrderItem> orderItems;
    private final LocalDateTime createdAt;
    private OrderStatus status;

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                "\n customer=" + customer.toString() +
                "\n orderItems=" + orderItems.toString() +
                "\n date=" + createdAt +
                "\n status=" + status +
                '}';
    }

    public Order(String orderId, Customer customer) {

        if(orderId==null)
            throw new IllegalArgumentException("orderId cannot be null");
        if(customer==null)
            throw new IllegalArgumentException("Customer cannot be null");

        this.orderId = orderId;
        this.customer = customer;
        this.createdAt = LocalDateTime.now();
        this.orderItems = new ArrayList<>();
        this.status = OrderStatus.NEW;
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getOrderItems() {
        return List.copyOf(orderItems);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem orderItem : orderItems) {
            total = total.add(orderItem.calculateSubTotal());
        }
        return total;
    }

    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException(
                    "Product cannot be null"
            );
        }

        if(quantity<=0) {
            throw new IllegalArgumentException("Quantity cannot be less than 0");
        }

        ensureOrderIsNew();

        OrderItem existingItem = findItemByProductId(product.getId());

        ProductSnapshot productSnapshot = new ProductSnapshot(product.getId(), product.getName(), product.getPrice());

        if (existingItem != null) {
            existingItem.increaseQuantity(quantity);
            existingItem.updateUnitPrice(product.getPrice());
        } else {
            orderItems.add(new OrderItem(productSnapshot, quantity));
        }
    }

    //Erase the entire an item in the OrderList shouldn't be considered to be a direct order
    //It should went through removeQuantity(Product,int) before truely erased
    //This way, this method do not need to check the condition again
    private void removeItem(OrderItem item) {
        orderItems.remove(item);
    }

    public void removeQuantity(Product product, int quantity) {
        if (product == null)
            throw new IllegalArgumentException("Product cannot be null");
        if(quantity <= 0)
            throw new IllegalStateException("Quantity must be greater than 0");

        ensureOrderIsNew();

        OrderItem existingItem = findItemByProductId(product.getId());

        if (existingItem == null)
            throw new IllegalStateException("Product cannot be found");


        if(existingItem.getQuantity() < quantity)
            throw new IllegalArgumentException("Decrease quantity cannot be higher than the order quantity");


        if(existingItem.getQuantity() == quantity) {
            removeItem(existingItem);
            return;
        }

        existingItem.decreaseQuantity(quantity);
    }

    private OrderItem findItemByProductId(String productId) {
        for (OrderItem item : orderItems) {
            if (Objects.equals(
                    item.getProductSnapshot().id(), productId)) {
                return item;
            }
        }

        return null;
    }

    public void place() {
        ensureOrderIsNew();

        if (orderItems.isEmpty()) {
            throw new IllegalStateException(
                    "Cannot place an empty order"
            );
        }

        status = OrderStatus.PLACED;
    }

    public void cancel(){
        ensureOrderIsNew();
        status = OrderStatus.CANCELLED;
    }

    private void ensureOrderIsNew(){
        if(status != OrderStatus.NEW){
            throw new IllegalStateException("Operation is not allowed for this order status");
        }
    }
}
