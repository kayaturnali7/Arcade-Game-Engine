package asteroids.scenes;

import engine.core.Engine;
import engine.core.Input;
import engine.systems.Scene;

// Let this be wildcard imports
import asteroids.entities.*;
import asteroids.ui.*;

import java.awt.Color;
import java.awt.event.KeyEvent;


public class GameScene extends Scene {
    private final double DRAG = 0.97;

    private Player player;
    private Score score;

    @Override
    protected void initialize() {
        setTitle("Asteroid Remake");
        setDimension(900,600);
        setBgColor(Color.BLUE);
    }

    @Override
    protected void onStart() {
        player = new Player(this);
        instantiate(player);

        score = new Score(this);
        instantiate(score);
    }


    @Override
    protected void onUpdate() {
        player.velocity.scale(DRAG);
    }
}
