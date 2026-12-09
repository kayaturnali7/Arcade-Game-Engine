package engine.data;

import engine.systems.SoundSystem;

import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.io.File;

public class SoundEffect {

    public final String label;
    public final double length;

    private boolean loop = false;
    private boolean paused = false;

    protected final FloatControl volumeControl;
    protected final Clip clip;
    
    public SoundEffect(File file) {
        clip = SoundSystem.getClip();
        SoundSystem.openClip(clip, file);

        if (clip != null && clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
            this.volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
        } else volumeControl = null;

        int periodIndex = file.getName().indexOf('.');
        this.label = file.getName().substring(0,periodIndex);
        length = getSecondsLength();
    }

    protected double getSecondsLength() {
        if (clip == null) return 0;
        return (double) clip.getMicrosecondLength() / 1_000_000;
    }

    public void play() {
        if (clip.isActive()) return;

        clip.stop();

        if (loop) {
            clip.setFramePosition(0);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } else {
            clip.setFramePosition(0);
            clip.start();
        }
    }

    public void setVolume(float volume) {
        if (volumeControl == null) return;
        volumeControl.setValue(convertToDB(volume));
        clip.flush();
    }

    public void pause() {
        if (paused) return;

        clip.stop();
        paused = true;
    }

    public void unpause() {
        if (!paused) return;

        clip.start();
        paused = false;
    }

    public boolean isLoop(){return loop;}

    public boolean isPaused(){return paused;}

    private float convertToDB(float volume) {
        volume = Math.clamp(volume/100, 0.0f, 1.0f);

        float dB;
        if (volume == 0.0f) {
            dB = volumeControl.getMinimum();
        } else {
            dB = (float) (20.0 * Math.log10(volume));
        }
        return dB;
    }
}

