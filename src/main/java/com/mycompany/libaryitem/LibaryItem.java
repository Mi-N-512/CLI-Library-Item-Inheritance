/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.libaryitem;

import java.util.ArrayList;

/**
 *
 * @author Contributor
 */
public class LibaryItem {
    
    public String title ;
    public String identifier ;
    public int publicationYear ;

    public LibaryItem(String title, String identifier, int publicationYear) {
        this.title = title;
        this.identifier = identifier;
        this.publicationYear = publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    
 public void displayItemDetails() {
        System.out.println("Title: " + title);
        System.out.println("Identifier: " + identifier);
        System.out.println("Publication Year: " + publicationYear);
       
    }
   
}
