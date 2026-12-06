package asteroids.scenes;

import engine.core.Engine;
import engine.core.Input;
import engine.systems.Scene;

// Let this be wildcard imports
import asteroids.entities.*;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.nio.file.Paths;

public class GameScene extends Scene {
    private final double DRAG = 0.97;

    private Player player;
    private TestEntity testEntity;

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

        testEntity = new TestEntity(this, "Test Entity");
        testEntity.moveTo(200, 200);

        instantiate(player);
        instantiate(testEntity);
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
