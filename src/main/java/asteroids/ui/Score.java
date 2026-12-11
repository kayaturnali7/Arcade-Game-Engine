package asteroids.ui;

import engine.objects.UIObject;
import engine.systems.Scene;
import engine.geometry.Rectangle;
import engine.geometry.Shape;

public class Score extends UIObject {

    public Score(Scene scene){
        super(scene, "Score");
        moveTo(100,100);
    
    }

    @Override
    protected Shape shapeInit() {
        return new Rectangle(50,25);
    } 

}