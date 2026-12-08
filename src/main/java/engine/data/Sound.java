import javax.sound.sampled.*;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class Sound {

    public final String label;
    public final double length;
    public boolean loop = false;

    private final Clip clip;
    
    public Sound(File file) {
        clip = Sound.getClip();
        AudioInputStream inputStream =  Sound.getAudioInputStream(file);

        clip.open(inputStream);
        label = file.getName();
        length = getLengthInSeconds();
    }

    public Sound(File file, String label) {
        clip = AudioSystem.getClip();
        AudioInputStream inputStream = Sound.getAudioInputStream(file);
        clip.open(inputStream);
        this.label = label;
        length = getLengthInSeconds();
    }  
    
    private double getLengthInSeconds() {
        if (clip == null) return 0;

        return clip.getMicrosecondLength() / 1_000_000;
    }

    public void play() {
        if (clip.isActive()) return;

        if (loop) {
            clip.setFramePosition(0);
            clip.loop(Integer.MAX_VALUE);
        } else {
            clip.setFramePosition(0);
            clip.start();
        }  
    }

    public static Clip getClip() {
        try {
            return AudioSystem.getClip();
        } catch (LineUnavailableException e) {
            System.out.println("Line Unavailable\n");
            e.printStackTrace();
            return null;
        }
    }

    public static AudioInputStream getAudioInputStream(File file) {
        try {
            return AudioSystem.getAudioInputStream(file);
        } catch (UnsupportedAudioFileException e) {
            System.out.println("File not accepted\n");
            e.printStackTrace();
            return null;
        } catch (IOException e) {
            System.out.println("IO Exception");
            e.printStackTrace();
            return null;
        }
    }


    





}