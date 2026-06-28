/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.storesystem2.Item;

/**
 *
 * @author HP
 */
public class Item {

    private int Id;
    private String name;
    private int quantity;
    private double price;
    private String type;

    public Item(int Id, String name, int quantity, double price, String type) {
        this.Id = Id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
    }

    public int getId() {
        return Id;
    }

    public String getName() {
        return name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "ID: " + Id + ", Name: " + name + " ,Quantity: " + quantity + ", Price: " + price + ", Type: " + type;
    }
}
