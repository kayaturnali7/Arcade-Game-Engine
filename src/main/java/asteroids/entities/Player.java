package asteroids.entities;

import engine.core.Input;

import engine.data.Vector2;
import engine.objects.PhysicObject;
import engine.geometry.Shape;
import engine.objects.Timer;
import engine.systems.Scene;
import engine.systems.SoundSystem;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

public class Player extends PhysicObject {
    private static final int ROTATION_SPEED = 4;
    private static final double THRUST = 0.17;

    private final Timer cooldown;

    public Player(Scene scene) {
        super(scene,"Player");

        double dur = SoundSystem.getSound("fire").length;
        cooldown = new Timer(dur, true);

        Dimension dimension = scene.dimension;
        moveTo(dimension.width/2, dimension.height/2);
    }


    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.drawPolygon(shape.verticesX, shape.verticesY, shape.numVertices);
    }

    @Override
    protected void onUpdate() {

        if (Input.isKeyPressed(KeyEvent.VK_SPACE) && cooldown.isFinished()){
            fireLaser();
        }

        if (Input.isKeyPressed(KeyEvent.VK_W)) {
            applyForce(direction,THRUST);
        }

        if (Input.isKeyPressed(KeyEvent.VK_A)) {
            rotate(ROTATION_SPEED);
        } else if (Input.isKeyPressed(KeyEvent.VK_D)) {
            rotate(-ROTATION_SPEED);
        }

        cooldown.update();
    }

    @Override
    protected Shape shapeInit() {
       Vector2[] vertices = new Vector2[] {
               new Vector2(-17,20), new Vector2(25,0), new Vector2(-17,-20)
       };

        return new Shape(vertices);
    }

    private void fireLaser() {
        Vector2 vertex = shape.getVertex(1);
        scene.instantiate(new Laser(scene, vertex.x, vertex.y, direction));
        scene.playSound("fire");
        cooldown.restart();


    }

    @Override
    public void onDestroy() {
        
    }

    @Override
    public void onCollision(PhysicObject object) {

    }
}
