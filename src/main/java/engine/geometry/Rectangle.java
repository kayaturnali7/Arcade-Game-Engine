package engine.geometry;

import engine.data.Vector2;

import java.awt.Color;

public class Rectangle extends Shape {
    protected final int width;
    protected final int height;

    public Rectangle(int width, int height, Color color) {
        super(
                new Vector2[]{
                 new Vector2(-width, height), new Vector2(-width, -height),
                 new Vector2(width, height), new Vector2(width, height)
                });

        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
