package com.learning.patterns.adapter;

/**
 * Concrete implementation of AdvancedMediaPlayer for VLC format
 */
public class VlcPlayer implements AdvancedMediaPlayer {
    
    @Override
    public void playVlc(String fileName) {
        System.out.println("Playing vlc file. Name: " + fileName);
    }
    
    @Override
    public void playMp4(String fileName) {
        // Do nothing - VLC player doesn't support MP4
    }
}
