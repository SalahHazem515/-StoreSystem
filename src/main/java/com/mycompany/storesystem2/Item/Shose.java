/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.storesystem2.Item;

/**
 *
 * @author HP
 */
public class Shose extends Item {

    private String style;
    private int size;
    private String color;

    public Shose(int Id, String name, int quantity, double price, String type, String style, int size, String colorf) {
        super(Id, name, quantity, price, type);
        this.style = style;
        this.size = size;
        this.color = color;
    }

    public String getStyle() {
        return style;
    }

    public int getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    @Override
    public String toString() {
        return super.toString() + ", Style: " + style + ", Size: " + size + ", Color: " + color;
    }
}
