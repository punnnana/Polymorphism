/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.workshopweek13;

/**
 *
 * @author puunypoonpoon
 */
public class Video extends Media implements Playable{
    
    private String resolution;
    
    public Video(String title, String author, String resolution) {
        super(title, author);
        this.resolution = resolution;
    }
    
    @Override
    public String getInfo() {
        return "Video: " + title + " by " + author + " Resolution: " + resolution;
    }
    
    @Override
    public void play() {
        System.out.println("Playing video: " + title);
    }

    @Override
    public void download() {
        System.out.println("Downloading video: " + title);
    }
    
}
