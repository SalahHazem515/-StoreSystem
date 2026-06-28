/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.storesystem2;

import static com.mycompany.storesystem2.StoreSystem2.mainMenu;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author HP
 */
public class FileManeger {

    public static void saveData(Store store, String filename) {
        File file = new File("C:\\Users\\HP\\Documents\\NetBeansProjects\\storeSystem\\src\\main\\java\\file\\"+ filename);
        if (file.exists()) {
            System.out.println("File is found.");
            mainMenu();
        } else {
            try {
                file.createNewFile();
                FileOutputStream fos = new FileOutputStream(file);
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(store);
                oos.close();
                fos.close();
                System.out.println("Data saved to file.");
            } catch (IOException ex) {
                System.out.println("Error saving data: " + ex.getMessage());
                mainMenu();
            }
        }
    }

    public static Store loadData(String filename) {
        File file = new File("C:\\Users\\HP\\Documents\\NetBeansProjects\\storeSystem\\src\\main\\java\\file" + filename);
        try {
            FileInputStream fos = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fos);
            return (Store) ois.readObject();
        } catch (FileNotFoundException f) {
            System.out.println("Error loading data: " + f.getMessage());
            mainMenu();
            return null;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            mainMenu();
            return null;
        }
    }

}
