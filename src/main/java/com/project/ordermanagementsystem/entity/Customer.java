package com.project.ordermanagementsystem.entity;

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

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    private void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Fullname cannot be blank");
        }
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    private void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be blank");
        }
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    private void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be blank");
        }
        this.phoneNumber = phoneNumber;
    }
}
