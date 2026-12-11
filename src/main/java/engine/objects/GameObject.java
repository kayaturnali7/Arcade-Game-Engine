package engine.objects;

import engine.systems.Scene;
import engine.systems.SceneManager;

import java.awt.Graphics2D;

public abstract class GameObject {

    public final Scene scene;
    public final SceneManager sceneManager;

    public final String identity = "abc";
    private boolean active = true;

    public GameObject(Scene scene){
        this.scene = scene;
        sceneManager = scene.getSceneManager();

        onStart();
    }

    public void update(){    
        onUpdate();
    }

    public abstract void draw(Graphics2D g2d);
    protected abstract void onStart();
    protected abstract void onUpdate();
    protected abstract void onDestroy();

    public boolean isActive(){
        return active;
    }

    public void destroy() {
        onDestroy();
        active = false;
    }

    public String getIdent() {
        return getIdent;
    }

    private void setIdent() {
        String className = this.getClass().getCanonicalName();
        System.out.println(className);
    }
}