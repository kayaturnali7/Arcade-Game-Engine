package systems;

import data.SoundEffect;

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

    public SoundSystem() {

    }

    public static void loadSounds(String path) {
        File soundsFolder = new File(path);

        if (!soundsFolder.exists()) {
            System.out.println();
            System.out.println("Cannot find sounds folder.");
            System.out.println("Make sure you have a folder named 'sounds' in the root directory.");
            System.exit(0);
        }

        File[] sounds = soundsFolder.listFiles();
        if (sounds == null) {
            System.out.println();
            System.out.println("'sounds' folder does not exist.");
            System.exit(0);
        }

        for (File file : sounds) {
            SoundEffect soundEffect = new SoundEffect(file);
            String label = soundEffect.label;

            soundEffects.put(label, soundEffect);
        }
    }

    public static void playSound(String label) {
        soundEffects.get(label).play();
    }

    public static SoundEffect getSound(String label) {
        return soundEffects.get(label);
    }

    public static Clip getClip() {
        try {
            return AudioSystem.getClip();
        } catch (LineUnavailableException e) {
            System.out.println("Line unavailable " + e.getMessage());
            return null;
        }
    }

    public static AudioInputStream getAudioInputStream(File file) {
        try {
            return AudioSystem.getAudioInputStream(file);
        } catch (UnsupportedAudioFileException e) {
            System.out.println("Unsupported audio file" + e.getMessage());
            return null;
        } catch (IOException e) {
            System.out.println("IOException " + e.getMessage());
        }
        return null;
    }

    public static void openClip(Clip clip, File file){
        if (clip == null) return;

        try {
            AudioInputStream inputStream =  SoundSystem.getAudioInputStream(file);
            clip.open(inputStream);
        } catch (LineUnavailableException e) {
            System.out.println("Line unavailable " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IOException " + e.getMessage());
        }
    }
}