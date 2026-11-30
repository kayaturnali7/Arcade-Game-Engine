package engine.systems;

import engine.geometry.Shape;
import engine.geometry.AABB;
import engine.actors.Drawable;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

public class RenderSystem {

    public void render(Graphics2D g2d, Scene scene){
        ArrayList<Drawable> drawables = scene.getDrawables();

        for (Drawable d : drawables){
            d.draw(g2d);
        }
    }

    private void drawShape(Graphics2D g2d, Shape shape){
        g2d.setColor(Color.WHITE);
        g2d.drawPolygon(shape.verticesX, shape.verticesY, shape.numVertices);
    }

    private void drawAABB(Graphics2D g2d, AABB aabb){
        int x = aabb.getX();
        int y = aabb.getY();
        int width = aabb.getWidth();
        int height = aabb.getHeight();

        g2d.setColor(Color.RED);
        g2d.drawRect(x, y ,width,height);
    }



}
