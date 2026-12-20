package com.project.ordermanagementsystem.entity;

public record ProductSnapshot(String id, String name) {
    public ProductSnapshot {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID cannot be null or blank");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or blank");
    }
}
