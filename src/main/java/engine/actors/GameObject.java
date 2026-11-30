package engine.actors;

import engine.systems.Scene;

public abstract class GameObject {

    public final Scene scene;
    public final String name;
    private boolean active = true;

    public GameObject(Scene scene, String name){
        this.scene = scene;
        this.name = name;
    }

    public void update(){    
        onUpdate();
    }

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