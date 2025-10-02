package com.learning.patterns.adapter;

/**
 * ADAPTER PATTERN - Target Interface
 * 
 * The Adapter pattern allows incompatible interfaces to work together.
 * It acts as a bridge between two incompatible interfaces.
 * 
 * Real-world example: Playing different audio formats through a single interface
 * 
 * Benefits:
 * - Allows classes with incompatible interfaces to work together
 * - Promotes code reusability
 * - Decouples the client from the implemented interface
 */
public interface MediaPlayer {
    /**
     * Play audio file
     * @param audioType type of audio (mp3, mp4, vlc)
     * @param fileName name of the file to play
     */
    void play(String audioType, String fileName);
}
