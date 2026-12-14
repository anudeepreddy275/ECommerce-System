package com.ecommerce;

public class Customer {

    String customerName;
    int customerId;
    String email;

    // Constructor
    Customer(String name, int id, String mail) {
        customerName = name;
        customerId = id;
        email = mail;
    }

    // Display customer details
    void displayCustomer() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Email: " + email);
    }
}


