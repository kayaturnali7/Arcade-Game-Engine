package asteroids.scenes;

import engine.core.Input;
import engine.systems.Scene;

import java.awt.event.KeyEvent;

public class MenuScene extends Scene {

    @Override
    protected void initialize() {

    }

    @Override
    protected void onStart() {
        setTitle("Menu");

    }

    @Override
    protected void onUpdate() {
        if (Input.isKeyPressed(KeyEvent.VK_LEFT)) {
            switchScene("Asteroid Remake");
        }
    }
}
