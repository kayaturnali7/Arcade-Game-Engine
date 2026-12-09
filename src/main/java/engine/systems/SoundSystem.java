package engine.systems;

import engine.data.SoundEffect;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

public class SoundSystem {

    private static final HashMap<String, SoundEffect> soundEffects = new HashMap<>();

    public SoundSystem(){
        loadAudioFiles();
    }

    private void loadAudioFiles(){
        File soundFolder = new File("src/main/java/asteroids/sounds");
        File[] files = soundFolder.listFiles();
        if (files == null) return;

        for (File file : files) {
            SoundEffect soundEffect = new SoundEffect(file);
            String label = soundEffect.label;
            soundEffects.put(label, soundEffect);
            System.out.println(label + " " + soundEffect.length);
        }
    }

    static void playSound(String label) {
        soundEffects.get(label).play();
    }

    public static SoundEffect getSound(String label) {
        return soundEffects.get(label);
    }

    public static Clip getClip() {
        try {
            return AudioSystem.getClip();
        } catch (LineUnavailableException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static AudioInputStream getAudioInputStream(File file) {
        try {
            return AudioSystem.getAudioInputStream(file);
        } catch (UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void openClip(Clip clip, File file){
        if (clip == null) return;
        try {
            AudioInputStream inputStream =  SoundSystem.getAudioInputStream(file);
            clip.open(inputStream);
        } catch (LineUnavailableException | IOException e) {
            e.printStackTrace();
        }
    }

}