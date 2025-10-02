package com.learning.patterns.facade;

// Facade Pattern - Simplifies complex subsystem interfaces
public class HomeTheaterFacade {
    private Amplifier amplifier;
    private DVDPlayer dvdPlayer;
    private Projector projector;
    private TheaterLights lights;
    private Screen screen;
    
    public HomeTheaterFacade() {
        this.amplifier = new Amplifier();
        this.dvdPlayer = new DVDPlayer();
        this.projector = new Projector();
        this.lights = new TheaterLights();
        this.screen = new Screen();
    }
    
    public String watchMovie(String movie) {
        StringBuilder result = new StringBuilder();
        result.append("Get ready to watch a movie...\n");
        result.append(lights.dim(10)).append("\n");
        result.append(screen.down()).append("\n");
        result.append(projector.on()).append("\n");
        result.append(projector.wideScreenMode()).append("\n");
        result.append(amplifier.on()).append("\n");
        result.append(amplifier.setSurroundSound()).append("\n");
        result.append(amplifier.setVolume(5)).append("\n");
        result.append(dvdPlayer.on()).append("\n");
        result.append(dvdPlayer.play(movie)).append("\n");
        return result.toString();
    }
    
    public String endMovie() {
        StringBuilder result = new StringBuilder();
        result.append("Shutting movie theater down...\n");
        result.append(lights.on()).append("\n");
        result.append(screen.up()).append("\n");
        result.append(projector.off()).append("\n");
        result.append(amplifier.off()).append("\n");
        result.append(dvdPlayer.stop()).append("\n");
        result.append(dvdPlayer.off()).append("\n");
        return result.toString();
    }
}

// Subsystem classes
class Amplifier {
    public String on() { return "Amplifier on"; }
    public String off() { return "Amplifier off"; }
    public String setSurroundSound() { return "Amplifier surround sound on"; }
    public String setVolume(int level) { return "Amplifier setting volume to " + level; }
}

class DVDPlayer {
    public String on() { return "DVD Player on"; }
    public String off() { return "DVD Player off"; }
    public String play(String movie) { return "DVD Player playing \"" + movie + "\""; }
    public String stop() { return "DVD Player stopped"; }
}

class Projector {
    public String on() { return "Projector on"; }
    public String off() { return "Projector off"; }
    public String wideScreenMode() { return "Projector in widescreen mode"; }
}

class TheaterLights {
    public String dim(int level) { return "Theater Lights dimming to " + level + "%"; }
    public String on() { return "Theater Lights on"; }
}

class Screen {
    public String up() { return "Theater Screen going up"; }
    public String down() { return "Theater Screen going down"; }
}
