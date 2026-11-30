package asteroids.entities;

import engine.core.InputHandler;

import engine.data.Vector2;
import engine.actors.PhysicObject;
import engine.actors.Drawable;
import engine.geometry.Shape;
import engine.systems.Scene;
import engine.geometry.ConvexPolygon;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

public class Player extends PhysicObject implements Drawable {
    private static final int ROTATION_SPEED = 4;
    private static final double THRUST = 0.17;

    private double cooldownTick = 0;

    public Player(Scene scene) {
        super(scene,"Player");
    }


    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.drawPolygon(shape.verticesX, shape.verticesY, shape.numVertices);
    }

    @Override
    protected void onUpdate() {

        if (InputHandler.isKeyPressed(KeyEvent.VK_SPACE) && cooldownTick == 0){
            fireLaser();
        }

        if (InputHandler.isKeyPressed(KeyEvent.VK_W)) {
            applyForce(direction,THRUST);
        }

        if (InputHandler.isKeyPressed(KeyEvent.VK_A)) {
            rotate(ROTATION_SPEED);
        } else if (InputHandler.isKeyPressed(KeyEvent.VK_D)) {
            rotate(-ROTATION_SPEED);
        }

        cooldownTick -= 1;
        if (cooldownTick <= 0) {
            cooldownTick = 0;
        }
    }

    @Override
    protected Shape shapeInit() {
        double side = 60;
        double base = side * (7.0 / 9.0);
        double height = Math.sqrt((Math.pow(side, 2)) - Math.pow((base / 2), 2));

        double dTop = height * ((double) 2 / 3);
        double dBase = height * ((double) 1 / 3);

        Vector2 v1 = new Vector2(0, -dTop);
        Vector2 v2 = new Vector2(-(base /2), dBase);
        Vector2 v3 = new Vector2(base/2, dBase);

        int[][] vertices = new int[][]{
                {(int) v1.getX(), (int) v2.getX(), (int) v3.getX()},
                {(int) v1.getY(), (int) v2.getY(), (int) v3.getY()}
        };

        return new ConvexPolygon(vertices, Color.white);
    }

    private void fireLaser() {
        Vector2 vertex = shape.getVertex(0);
        scene.instantiate(new Laser(scene, vertex.x, vertex.y, direction));
        scene.playSound("fire");

        cooldownTick = 26;
    }

    @Override
    public void onDestroy() {

    }

    @Override
    public void onCollision(PhysicObject object) {

    }


}
