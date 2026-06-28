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
public class Store {

    private static ArrayList<Item> items = new ArrayList<>();
    private static ArrayList<Customer> customers = new ArrayList<>();

   

    public void addItem(Item item) {
        items.add(item);
        System.out.println(item.getName() + " added to store inventory.");
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);

        System.out.println(customer.getCustomerName() + " was added with empty shopping cart Successfully.");
    }

    public void printItems() {
        System.out.println(items.size());
        for (Item item : items) {
            System.out.println(item);
        }
    }

    public void findItem(String name) {
        for (Item item : items) {
            if (name.equals(item.getName())) {
                System.out.println(item);
                
                return;
            }else{
                System.out.println("The Item "+name+" is not founded.");
            }
        }
    }

    public Item findItemById(int itemId) {
        for (Item item : items) {
            if (item.getId() == itemId) {
                return item;
            }
        }
        mainMenu();

        return null;
    }

    public Customer findCustomer(int number) {
        for (Customer cuctomer : customers) {
            if (cuctomer.getCustomerNum() == number) {
                return cuctomer;
            }
        }
        
        return null;
    }
}
