package com.project.ordermanagementsystem.entity;

import java.math.BigDecimal;

public record ProductSnapshot(String id, String name, BigDecimal unitPrice) {
    public ProductSnapshot {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID cannot be null or blank");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or blank");
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Unit price cannot be less than or equal 0");
    }
}
