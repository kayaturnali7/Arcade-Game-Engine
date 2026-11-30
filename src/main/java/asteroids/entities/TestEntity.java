package asteroids.entities;

import engine.actors.PhysicObject;
import engine.actors.Drawable;
import engine.geometry.Circle;
import engine.geometry.Shape;
import engine.systems.Scene;

import java.awt.Color;
import java.awt.Graphics2D;

public class TestEntity extends PhysicObject implements Drawable {

    private static final Color COLOR = Color.WHITE;

    public TestEntity(Scene scene, String name){
        super(scene, name);
    }

    @Override
    protected void onUpdate() {

    }

    @Override
    protected Shape shapeInit() {
        return new Circle(50, 16, COLOR);
    }

    @Override
    public void onCollision(PhysicObject object) {
        
    }
    
    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.drawPolygon(shape.verticesX, shape.verticesY, shape.numVertices);
    }

    @Override
    public void onDestroy() {
        System.out.println(this + " destroyed");
    }
}
