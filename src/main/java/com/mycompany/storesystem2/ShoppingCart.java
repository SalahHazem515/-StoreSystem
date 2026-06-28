/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.storesystem2;

import com.mycompany.storesystem2.Item.Item;
import static com.mycompany.storesystem2.StoreSystem2.mainMenu;
import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class ShoppingCart {

    private ArrayList<Item> items;
    private double totalPrice;

    public ShoppingCart() {
        items = new ArrayList<>();
        totalPrice = 0;
    }

    public void addPurchess(Item item, int quantity) {
        int newQuantity = item.getQuantity();
        if (item.getQuantity() >= quantity) {
            newQuantity = item.getQuantity() - quantity;
            item.setQuantity(newQuantity);
            items.add(new Item(item.getId(), item.getName(), quantity, item.getPrice(), item.getType()));
            totalPrice = quantity * item.getPrice();
            System.out.println("The item is [" + item.getName() + "[ " + quantity + "]]adding to shopping cart is success.");
        } else {
            System.out.println("Sorry the required quantity is not available, the available quantity is [ " + newQuantity+"], try again!");
        }
    }

    public void viewItems() {
        if (items.isEmpty()) {
            System.out.println("The cart is empty.");
        } else {
            for (Item item : items) {
                System.out.println(item);
            }
            System.out.println("Total price: " + totalPrice);
        }
        mainMenu();
    }

    public void emptyShoppingCart() {
        items.clear();
        System.out.println("Shopping cart has been emptied.");
        mainMenu();
    }
}
