package asteroids.entities;

import engine.objects.PhysicObject;
import engine.geometry.Circle;
import engine.geometry.Shape;
import engine.systems.Scene;
import engine.util.MathUtil;

import java.awt.Color;
import java.awt.Graphics2D;

public class TestEntity extends PhysicObject {



    public TestEntity(Scene scene, String name, double x, double y){
        super(scene, name);
        moveTo(x,y);
    }

    @Override
    protected void onUpdate() {
    }

    @Override
    protected Shape shapeInit() {
        int radius = MathUtil.random(5,7);
        return new Circle(radius, Circle.Resolution.HIGH);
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
