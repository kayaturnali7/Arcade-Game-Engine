package engine.geometry;

import engine.data.Vector2;
import engine.util.VectorMath;

import java.awt.Color;
import java.util.Arrays;

public class Shape {
    private final int[][] baseVertices;
    public final int numVertices;

    public final int[] verticesX;
    public final int[] verticesY;

    public final AABB AABB = new AABB();

    public Shape(Vector2[] vertices) {
        this.baseVertices = generateVertices(vertices);
        this.numVertices = baseVertices[0].length;

        this.verticesX = new int[numVertices];
        this.verticesY = new int[numVertices];
        
    }

    private int[][] generateVertices(Vector2[] vertexList){
        int len = vertexList.length;
        int[][] vertices = new int[2][len];

        for (int i = 0; i < len; i++) {
            vertices[0][i] = (int) vertexList[i].x;
            vertices[1][i] = (int) vertexList[i].y;
        }

        return vertices;
    }

    private void updateVertices(double x, double y, double direction){
        double cos = Math.cos(Math.toRadians(-direction));
        double sin = Math.sin(Math.toRadians(-direction));

        for (int i = 0; i < numVertices; i++){
            double initialX = baseVertices[0][i];
            double initialY = baseVertices[1][i];

            verticesX[i] = (int) x + (int) VectorMath.rotationX(initialX, initialY, cos, sin);
            verticesY[i] = (int) y + (int) VectorMath.rotationY(initialX, initialY, cos, sin);
        }
    }

    public void update(Vector2 position, double direction){
        updateVertices(position.x, position.y, direction);
        AABB.update(verticesX, verticesY);
    }

    public Vector2 getVertex(int index) {
        double x = verticesX[index];
        double y = verticesY[index];

        return new Vector2(x,y);
    }

}
