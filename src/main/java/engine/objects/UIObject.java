package engine.objects;

import engine.systems.Scene;
import engine.geometry.Shape;

import java.awt.Font;
import java.awt.Graphics2D;


public abstract class UIObject extends ShapeObject {

    private String text = "";
    private Font font = new Font("Arial", Font.PLAIN, 10);


    public UIObject(Scene scene){
        super(scene);
    }

    protected abstract Shape shapeInit();

    @Override
    public void draw(Graphics2D g2d) {
        if (shape != null) {
            g2d.drawPolygon(shape.verticesX, shape.verticesY, shape.numVertices);
            if (!text.isBlank()){
                g2d.setFont(font);
                float x = (float) (position.x - (double) shape.AABB.getWidth() /2);
                float y = (float) position.y + ((float) font.getSize() /2);
                g2d.drawString(text, x,y);
            }
        } else {
            if (!text.isBlank()){
                g2d.setFont(font);
                float x = (float) position.x;
                float y = (float) position.y + ((float) font.getSize());
                g2d.drawString(text, x,y);
            }
        }
    }

    @Override
    public void moveTo(double x, double y) {
        if (shape != null) {
            double width = shape.AABB.getWidth();
            double height = shape.AABB.getHeight();

            position.set(x+(width/2), y+(height/2));
        } else {
            position.set(x, y);
        }

    }

    public void setText(String text){
        this.text = text;
    }

    public void setFont(Font font) {
        this.font = font;
    }

}