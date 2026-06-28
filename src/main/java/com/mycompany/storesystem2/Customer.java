/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.storesystem2;

/**
 *
 * @author HP
 */
public class Customer {
    private int customerNum;
    private String customerName;
    private ShoppingCart cart;

    public Customer(int customerNum, String customerName) {
        this.customerNum = customerNum;
        this.customerName = customerName;
        this.cart = new ShoppingCart();
    }

    public int getCustomerNum() {
        return customerNum;
    }

    public String getCustomerName() {
        return customerName;
    }

    public ShoppingCart getCart() {
        return cart;
    }
    @Override
    public String toString() {
        return "Customer ID: " + customerNum + ", Name: " + customerName;
    }
}
