package engine.objects;

import engine.systems.Scene;
import engine.systems.SceneManager;

import java.awt.Graphics2D;

public abstract class  GameObject {

    public final Scene scene;
    public final SceneManager sceneManager;

    public final String identity;
    private boolean active = true;

    public GameObject(Scene scene){
        this.scene = scene;
        sceneManager = scene.getSceneManager();

        String className = this.getClass().getName();
        int index = 0;
        for (int i = 0; i < className.length(); i++) {
            if (className.charAt(i) == '.') index = i;
        }
        identity = className.substring(index+1);
    }

    public GameObject(Scene scene, String identity){
        this.scene = scene;
        sceneManager = scene.getSceneManager();

        this.identity = identity;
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

    public void destroy() {
        onDestroy();
        active = false;
    }

    public String getIdentity() {
        return identity;
    }
}