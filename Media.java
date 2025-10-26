/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.workshopweek13;

/**
 *
 * @author puunypoonpoon
 */
public abstract class Media {
    String title;
    String author;

    public Media(String title , String author) {
        this.title = title;
        this.author = author;
    }
    
    public abstract String getInfo();
    
}
