package asteroids.scenes;

import engine.core.Engine;
import engine.core.Input;
import engine.objects.GameObject;
import engine.systems.Scene;

// Let this be wildcard imports
import asteroids.entities.*;
import engine.util.MathUtil;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.nio.file.Paths;
import java.util.Random;

public class GameScene extends Scene {
    private final double DRAG = 0.97;

    private Player player;

    @Override
    protected void initialize() {
        loadAudioFiles(Paths.get("src/main/java/asteroids/sounds")); 
        setTitle("Asteroid Remake");
        setDimension(900,600);
        setBgColor(Color.BLACK);
    }

    @Override
    protected void onStart() {
        player = new Player(this);
        player.moveTo(dimension.width/2, dimension.height/2);

        for (int i = 0; i < 1500; i++) {
            double x = MathUtil.random(20, dimension.width-20);
            double y = MathUtil.random(20, dimension.height-20);
            TestEntity t = new TestEntity(this, "Test Entity #" + i, x, y);

            instantiate(t);
        }

        instantiate(player);
    }


    @Override
    protected void onUpdate() {
        setTitle("Asteroid Remake " + Engine.CURRENT_FPS);

        player.velocity.scale(DRAG);

        if (Input.isKeyPressed(KeyEvent.VK_RIGHT)) {
            switchScene("Menu");
        }
    }
}
