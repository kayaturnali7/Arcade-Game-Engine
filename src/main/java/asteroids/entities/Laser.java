package asteroids.entities;

import engine.geometry.Rectangle;
import engine.geometry.Shape;
import engine.systems.Scene;
import engine.core.Engine;
import engine.objects.PhysicObject;

import java.awt.Color;
import java.awt.Graphics2D;

public class Laser extends PhysicObject {
    private static final int SIZE = 2;
    private static final double LIFE_TIME = 0.6;
    private static final Rectangle SHAPE = new Rectangle(SIZE, SIZE);

    private int lifeTick = 0;

    public Laser(Scene scene, double x, double y, double direction){
        super(scene, "laser");
        moveTo(x,y);
        setVelocity(direction, 20); 
    }

    @Override
    protected void onUpdate() {
        double lifeTimeFrames = LIFE_TIME * Engine.FPS;

        if (lifeTick >= lifeTimeFrames){
            destroy();
        } else{
            lifeTick += 1;
        }
    }

    @Override
    protected Shape shapeInit() {
        return SHAPE;
    }


    @Override
    public void onCollision(PhysicObject object) {

    }

    @Override
    public void onDestroy() {

    }

     @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.drawPolygon(shape.verticesX, shape.verticesY, shape.numVertices);
    }
}
