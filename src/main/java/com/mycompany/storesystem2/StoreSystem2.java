/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.storesystem2;

import com.mycompany.storesystem2.Item.Book;
import com.mycompany.storesystem2.Item.Game;
import com.mycompany.storesystem2.Item.Item;
import com.mycompany.storesystem2.Item.Shose;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class StoreSystem2 {

    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        mainMenu();
    }

    public static void mainMenu() {
        Store store = new Store();

        System.out.println("1.Add a new Item to the Store.");
        System.out.println("2.Add a new Customer to the Store.");
        System.out.println("3.Add an item to Customer shopping cart.");
        System.out.println("4.View the item in the Customer shopping cart.");
        System.out.println("5.Empty Customer shopping cart.");
        System.out.println("6.Search for a broduct name inside the store.");
        System.out.println("7.Save the data to a file.");
        System.out.println("8.Import data from a file.");
        System.out.println("9.Exit the program.");
        System.out.println("Enter your choes:");
        int option = s.nextInt();
        s.nextLine();
        if (option >= 0 && option < 10) {
            switch (option) {
                case 1:
                    boolean choice = true;
                    while (choice) {
                        System.out.println("Add Item Operation:");
                        System.out.print("The item number is: ");
                        int id = s.nextInt();
                        s.nextLine();
                        System.out.print("The item name is: ");
                        String name = s.nextLine().toLowerCase();
                        System.out.print("Please enter the quantity: ");
                        int quantity = s.nextInt();
                        System.out.print("Please enter the price: ");
                        double price = s.nextDouble();
                        s.nextLine();
                        System.out.println("Please enter the type of item Book , Shose , Game");
                        String type = s.nextLine().toLowerCase();
                        if ("book".equals(type)) {
                            System.out.println("Please enter the Author Name:");
                            String authorName = s.nextLine();
                            System.out.println("Please enter the langauge:");
                            String language = s.nextLine();
                            Book book = new Book(id, name, quantity, price, type, authorName, language);
                            store.addItem(book);
                        } else if ("shose".equals(type)) {
                            System.out.println("Please enter thr style:");
                            String style = s.nextLine();
                            System.out.println("Please enter thr size:");
                            int size = s.nextInt();
                            s.nextLine();
                            System.out.println("Please enter thr color:");
                            String color = s.nextLine();
                            Shose shose = new Shose(id, name, quantity, price, type, style, size, color);
                            store.addItem(shose);
                        } else if ("game".equals(type)) {
                            System.out.println("Please enter thr release Date:");
                            String releaseDate = s.nextLine();
                            System.out.println("Please enter thr company Name:");
                            String companyName = s.nextLine();
                            System.out.println("Please enter thr rating:");
                            int rating = s.nextInt();
                            s.nextLine();
                            Game game = new Game(id, name, quantity, price, type, releaseDate, companyName, rating);
                            store.addItem(game);
                        }
                        System.out.println("Do you want to add another item(y/n)");
                        String select = s.nextLine().toLowerCase();
                        if ("y".equals(select)) {
                            choice = true;
                        } else {
                            choice = false;
                        }
                    }
                    mainMenu();
                    break;

                case 2:
                    boolean select = true;
                    while (select) {
                        System.out.println("Add new Customer Operation :");
                        System.out.print("The customer number is: ");
                        int customernum = s.nextInt();
                        s.nextLine();
                        System.out.println("Please enter the customer name:");
                        String customerName = s.nextLine();
                        Customer customer = new Customer(customernum, customerName);
                        store.addCustomer(customer);
                        System.out.println("Do you want add another Customer(y/n)");
                        String o = s.nextLine().toLowerCase();
                        if ("y".equals(o)) {
                            select = true;
                        } else {
                            select = false;
                        }
                        select = false;
                    }
                    mainMenu();
                    break;

                case 3:
                    boolean c = true;
                    while (c) {
                        System.out.println("Add Item to Customer Cart Operation :");
                        System.out.print("Please Enter the customer number: ");
                        int custnum = s.nextInt();
                        s.nextLine();
                        Customer customer = store.findCustomer(custnum);
                        if (customer != null) {
                            System.out.println("The customer no: " + customer.getCustomerNum() + " ,The customer name: " + customer.getCustomerName());
                            System.out.println("Items in the store :");
                            store.printItems();
                            System.out.print("Enter your choice item: ");
                            int choiceItem = s.nextInt();
                            Item item = store.findItemById(choiceItem);
                            if (item != null) {
                                System.out.print("Enter the quantity you need: ");
                                int quantityNeeeded = s.nextInt();
                                s.nextLine();
                                customer.getCart().addPurchess(item, quantityNeeeded);
                            } else {
                                System.out.println("Item not foud.");
                            }
                        } else {
                            System.out.println("Customer not found.");
                        }
                        System.out.println("Do you want to add another item to shopping cart (y/n)");
                        String i = s.nextLine().toLowerCase();
                        if ("y".equals(i)) {
                            c = true;
                        } else {
                            c = false;
                        }
                    }
                    mainMenu();
                    break;
                case 4:
                    System.out.println("View the item in Customer shopping cart Operation:");
                    System.out.print("Enter customer number: ");
                    int num = s.nextInt();
                    s.nextLine();
                    Customer cus = store.findCustomer(num);
                    if (cus != null) {
                        cus.getCart().viewItems();
                    } else {
                        System.out.println("Customer not found.");
                        mainMenu();

                    }
                case 5:
                    System.out.print("Please enter customer number :");
                    int cusnum = s.nextInt();
                    s.nextLine();
                    Customer cust = store.findCustomer(cusnum);
                    if (cust != null) {
                        cust.getCart().emptyShoppingCart();
                    } else {
                        System.out.println("Customer not found.");
                        mainMenu();
                    }

                case 6:
                    System.out.println("Serach for a product name inside the store.");
                    System.out.print("Enter the name product you want to search for: ");
                    String name = s.nextLine().toLowerCase();
                    store.findItem(name);
                    mainMenu();

                    break;
                case 7:
                    System.out.println("Enter the name of file to save the data inside:");
                    String nameFile = s.nextLine();
                    FileManeger.saveData(store, nameFile);
                    break;
                case 8:
                    System.out.println("Enter the file name would you search :");
                    String shearchName = s.nextLine();
                    FileManeger.loadData(shearchName);
                    break;
                case 9:
                    System.exit(0);
                    break;
            }
        } else {
            System.out.println("The number is not in chose.");
            mainMenu();
        }

    }
}
