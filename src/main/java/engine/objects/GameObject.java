package engine.objects;

import engine.systems.Scene;
import engine.systems.SceneManager;

import java.awt.Graphics2D;

public abstract class  GameObject {

    public final Scene scene;
    public final SceneManager sceneManager;

    public final String name;
    private boolean active = true;

    public GameObject(Scene scene, String name){
        this.scene = scene;
        sceneManager = scene.getSceneManager();

        this.name = name;
    }

    public void update(){    
        onUpdate();
    }

    public abstract void draw(Graphics2D g2d);
    protected abstract void onUpdate();
    protected abstract void onDestroy();

    public boolean isActive(){
        return active;
    }

    public void destroy(){
        onDestroy();
        active = false;
    }

    public String getName(){
        return name;
    }
}