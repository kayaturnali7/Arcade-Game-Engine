package engine.systems;

import engine.geometry.Shape;
import engine.geometry.AABB;
import engine.actors.GameObject;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

public class RenderSystem {

    public void render(Graphics2D g2d, Scene scene){
        ArrayList<GameObject> gameObjects = scene.getGameObjects();

        for (GameObject object : gameObjects){
            object.draw(g2d);
        }
    }



}
