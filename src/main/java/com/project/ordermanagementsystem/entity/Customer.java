package com.project.ordermanagementsystem.entity;

import lombok.Getter;

@Getter
public class Customer {
    private final String id;
    private String fullName;
    private String email;
    private String phoneNumber;

    @Override
    public String toString() {
        return "Customer{" +
                "id='" + id + '\'' +
                "\n fullname='" + fullName + '\'' +
                "\n email='" + email + '\'' +
                "\n phonenumber='" + phoneNumber + '\'' +
                '}';
    }

    public Customer(String id, String fullName, String email, String phoneNumber) {
        if(id == null)
            throw new IllegalArgumentException("Customer ID cannot be null");

        this.id = id;
        setFullName(fullName);
        setEmail(email);
        setPhoneNumber(phoneNumber);
    }

    private void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Fullname cannot be blank");
        }
        this.fullName = fullName;
    }

    private void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be blank");
        }
        this.email = email;
    }

    private void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be blank");
        }
        this.phoneNumber = phoneNumber;
    }
}
