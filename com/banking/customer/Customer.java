package com.banking.customer;

public class Customer {
    private static int id = 1000;
    private String customerId = "CT";
    private String name;
    private String email;
    private String phone;

    // TODO: Create parameterized constructor using this.
    // TODO: Generate getters and setters.
    // TODO: Add displayCustomerDetails().
    public Customer(String name, String email, String phone) {
        this.customerId = customerId + ++id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void displayCustomerDetails() {
        System.out.println("Name:" + name + " CustomerId:" + customerId + " Email:" + email + " Phone:" + phone);
    }

    @Override
    public String toString() {
        return "Customer [customerId=" + customerId + ", name=" + name + ", email=" + email + ", phone=" + phone + "]";
    }

}