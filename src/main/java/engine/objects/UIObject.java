package engine.objects;

import engine.objects.ShapeObject;
import engine.systems.Scene;

import java.awt.Graphics2D;

import engine.geometry.Rectangle;
import engine.geometry.Shape;

public abstract class UIObject extends ShapeObject {

    String text;


    public UIObject(Scene scene){
        super(scene);
        
    }

     
    protected abstract Shape shapeInit();

    @Override
    public void draw(Graphics2D g2d) {
        if (shape == null) return;
        g2d.drawPolygon(shape.verticesX, shape.verticesY, shape.numVertices);
    }

    @Override
    protected void onUpdate() {


    }

    @Override
    protected void onDestroy() {

    }

}