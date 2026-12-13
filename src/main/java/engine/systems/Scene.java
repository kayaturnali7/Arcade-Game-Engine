package engine.systems;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Dimension;
import java.util.ArrayList;

import engine.objects.PhysicObject;
import engine.objects.GameObject;

public abstract class Scene {

    private SceneManager sceneManager = null;
    private final PhysicSystem physicSystem;

    public String title;
    public Dimension dimension = new Dimension();
    public Color bgColor = Color.BLACK;

    protected final ArrayList<GameObject> gameObjects = new ArrayList<>();
    private final ArrayList<GameObject> pendingGameObjects = new ArrayList<>();

    protected final ArrayList<PhysicObject> physicObjects = new ArrayList<>();
    private final ArrayList<PhysicObject> pendingPhysicObjects = new ArrayList<>();

    public Scene(){
        physicSystem = new PhysicSystem();

        initialize();
        onStart();
        updateLists();
    }

    public void playSound(String label) {
        SoundSystem.playSound(label);
    }

    private void updateLists() {
        if(!pendingGameObjects.isEmpty()){
            gameObjects.addAll(pendingGameObjects);
            pendingGameObjects.clear();
        }

          if(!pendingPhysicObjects.isEmpty()){
            physicObjects.addAll(pendingPhysicObjects);
            pendingPhysicObjects.clear();
        }
        
        gameObjects.removeIf(object -> !object.isActive());
        physicObjects.removeIf(physicObject -> !physicObject.isActive());
    }

    public void update(){
        onUpdate();

        for (GameObject gameObject : gameObjects) {
            gameObject.update();
        }

        updateLists();

        physicSystem.update(physicObjects);
    }

    public void render(Graphics2D g2d) {
        for (GameObject object : gameObjects){
            object.draw(g2d);
        }
    }

    protected abstract void onUpdate();
    protected abstract void onStart();
    protected abstract void initialize();

    public void instantiate(GameObject object){
        pendingGameObjects.add(object);
        if (object instanceof PhysicObject) {
            pendingPhysicObjects.add((PhysicObject) object);
        }
    }

    public void setDimension(int width, int height){
        dimension.setSize(width, height);
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setBgColor(Color color){
        this.bgColor = color;
    }

    public void setSceneManager(SceneManager manager) {if (sceneManager == null) sceneManager = manager;}
    public SceneManager getSceneManager(){return sceneManager;}
}