/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.workshopweek13;

/**
 *
 * @author puunypoonpoon
 */
public class Song extends Media implements Playable{
    
    private int duration;
    
    public Song(String title, String author, int duration){
        super(title, author);
        this.duration = duration;
    }
    
    @Override
    public String getInfo() {
        return "Song: " + title + " by " + author + " Duration: " + duration + " s";
    }

    @Override
    public void play() {
        System.out.println("Playing song: " + title);
    }

    @Override
    public void download() {
        System.out.println("Downloading song: " + title);
    }
    
}
