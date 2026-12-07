package engine.geometry;

import engine.data.Vector2;

public class Circle extends Shape {

    public enum Resolution{
        LOW,
        HIGH,
    }

    public final int radius;

    public Circle(int radius, Resolution resolution) {
        super(Circle.generateVertices(radius, resolution));
        this.radius = radius;
    }

    private static Vector2[] generateVertices(int radius, Resolution resolution) {
        if (resolution == Resolution.LOW) return generateVertices18(radius); else return generateVertices36(radius);
    }

    private static Vector2[] generateVertices36(int radius) {
        int res = 36; int step = 360/res; int angle = 0;
        Vector2[] vertices = new Vector2[res];

        for (int i = 0; i < res; i++) {
            double x = Math.cos(Math.toRadians(angle)) * radius;
            double y = Math.sin(Math.toRadians(angle)) * radius;

            vertices[i] = new Vector2(x,y);
            angle += step;
        }

        return vertices;
    }

    private static Vector2[] generateVertices18(int radius) {
        int res = 18; int step = 360/res; int angle = 0;
        Vector2[] vertices = new Vector2[res];

        for (int i = 0; i < res; i++) {
            double x = Math.cos(Math.toRadians(angle)) * radius;
            double y = Math.sin(Math.toRadians(angle)) * radius;

            vertices[i] = new Vector2(x,y);
            angle += step;
        }

        return vertices;
    }
}
