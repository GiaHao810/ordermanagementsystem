package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public class OrderItem {
    private Product product;
    private int quantity;
    private BigDecimal subTotal;
    private BigDecimal unitPriceAtPurchase;

    public BigDecimal calculateSubTotal(){
        return this.subTotal = this.unitPriceAtPurchase.multiply(new BigDecimal(quantity));
    }
}
