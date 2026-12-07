package engine.geometry;

import engine.data.Vector2;

import java.awt.Color;
import java.awt.Graphics2D;

public class AABB {
    private final Vector2 min = new Vector2(0,0);
    private final Vector2 max = new Vector2(0,0);

    private int x, y;

    private int width;
    private int height;

    protected void update(int[] verticesX, int[] verticesY){
        int minX = verticesX[0];
        int minY = verticesY[0];

        int maxX = verticesX[0];
        int maxY = verticesY[0];

        for (int i = 1; i < verticesX.length; i++){
            int currentX = verticesX[i];
            int currentY = verticesY[i];

            if (currentX < minX) minX = currentX;
            if (currentY < minY) minY = currentY;
            if (currentX > maxX) maxX = currentX;
            if (currentY > maxY) maxY = currentY;
        }

        x = minX;
        y = minY;

        this.width = maxX- minX;
        this.height = maxY - minY;

        this.min.set(minX, minY);
        this.max.set(maxX, maxY);
    }

    public void draw(Graphics2D g2d) {
        g2d.setColor(Color.RED);
        g2d.drawRect(x,y,width,height);
    }
    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    public Vector2 getMin(){
        return min;
    }

    public Vector2 getMax(){
        return max;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}