/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.workshopweek13;

/**
 *
 * @author puunypoonpoon
 */
public class Podcast extends Media implements Playable{
    
    private int episode;
    
    public Podcast(String title, String author, int episode){
        super(title, author);
        this.episode = episode;
    }
    
    @Override
    public String getInfo(){
        return "Podcast: " + title + " by " + author + " Episode: " + episode;
    }

    @Override
    public void play() {
        System.out.println("Playing podcast: " + title);
    }

    @Override
    public void download() {
        System.out.println("Downloading podcast: " + title);
    }
    
}
