package com.learning.patterns.adapter;

/**
 * Adaptee Interface - Interface for advanced media players
 */
public interface AdvancedMediaPlayer {
    void playVlc(String fileName);
    void playMp4(String fileName);
}
