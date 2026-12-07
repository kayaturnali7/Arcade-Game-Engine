package engine.objects;

import engine.geometry.Shape;
import engine.data.Vector2;
import engine.systems.Scene;

import java.awt.Graphics2D;

public abstract class ShapeObject extends GameObject {
    
    public final Shape shape;

    protected final Vector2 position = new Vector2(0,0);
    protected double direction = 0;

    public ShapeObject(Scene scene, String name) {
        super(scene, name);
        this.shape = shapeInit();
    }

    protected abstract Shape shapeInit();
    public abstract void draw(Graphics2D g2d);

    @Override
    public void update() {
        onUpdate();
        shape.update(position, direction);
        direction %= 360;
    }

    public void moveTo(double x, double y) {
        position.set(x,y);
    }

    
    public void moveTo(Vector2 v) {
        position.set(v);
    }

    public void rotateTo(double angle) {
        direction = angle;
    }

    public void rotate(double amount) {
        direction += amount;
    }
}