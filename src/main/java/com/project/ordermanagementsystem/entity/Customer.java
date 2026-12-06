package com.project.ordermanagementsystem.entity;

public class Customer {
    private String id;
    private String fullname;
    private String email;
    private String phonenumber;

    @Override
    public String toString() {
        return "Customer{" +
                "id='" + id + '\'' +
                "\n fullname='" + fullname + '\'' +
                "\n email='" + email + '\'' +
                "\n phonenumber='" + phonenumber + '\'' +
                '}';
    }

    public Customer(String id, String fullname, String email, String phonenumber) {
        setId(id);
        setFullname(fullname);
        setEmail(email);
        setPhonenumber(phonenumber);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        if (fullname == null || fullname.isBlank()) {
            throw new IllegalArgumentException("Fullname cannot be blank");
        }
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be blank");
        }
        this.email = email;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        if (phonenumber == null || phonenumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be blank");
        }
        this.phonenumber = phonenumber;
    }
}
