/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.storesystem2.Item;

/**
 *
 * @author HP
 */
public class Game extends Item {

    private String releaseData;
    private String companyName;
    private int rating;

    public Game(int Id, String name, int quantity, double price, String type, String releaseData, String companyName, int rating) {
        super(Id, name, quantity, price, type);
        this.releaseData = releaseData;
        this.companyName = companyName;
        this.rating = rating;
    }

    public String getReleaseData() {
        return releaseData;
    }

    public String getCompanyName() {
        return companyName;
    }

    public int getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return super.toString() + ", Release Date: " + releaseData + ", Company: " + companyName + ", Rating: " + rating;
    }
}
