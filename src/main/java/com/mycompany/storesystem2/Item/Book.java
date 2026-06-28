/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.storesystem2.Item;

/**
 *
 * @author HP
 */
public class Book extends Item {

    private String autherName;
    private String langauge;

    public Book(int Id, String name, int quantity, double price, String type, String autherName, String langauge) {
        super(Id, name, quantity, price, type);
        this.autherName = autherName;
        this.langauge = langauge;
    }

    public String getAutherName() {
        return autherName;
    }

    public String getLangauge() {
        return langauge;
    }

    @Override
    public String toString() {
        return super.toString() + ", Author: " + autherName + ", Language: " + langauge;
    }
}
