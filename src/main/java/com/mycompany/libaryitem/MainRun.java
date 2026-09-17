/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libaryitem;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Contributor
 */
public class MainRun {
     public static void main(String[] args) {
    
        ArrayList<LibaryItem> items = new ArrayList<>();

        // Add some books and DVDs to the list
        items.add(new Book(356,"Hello3", "BOOK1", 2020));
        items.add(new DVD(142,"New world 5", "DVD1", 2023));
        items.add(new Book(210,"classic", "BOOK2", 1996));
        items.add(new DVD(230,"Saturn nemisis", "DVD2", 2014));

        for (LibaryItem item : items) {
            item.displayItemDetails();

        }
}
}