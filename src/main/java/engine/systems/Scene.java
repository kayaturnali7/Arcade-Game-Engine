package engine.systems;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.stream.Stream;

import engine.core.Engine;
import engine.objects.PhysicObject;
import engine.objects.GameObject;

import java.awt.Dimension;

public abstract class Scene {

    private final PhysicSystem physicSystem;

    public String title;
    public Dimension dimension = new Dimension();
    public Color bgColor;

    protected final ArrayList<GameObject> gameObjects = new ArrayList<>();
    protected final ArrayList<GameObject> pendingGameObjects = new ArrayList<>();

    protected final ArrayList<PhysicObject> physicObjects = new ArrayList<>();
    protected final ArrayList<PhysicObject> pendingPhysicObjects = new ArrayList<>();

    public Scene(){
        physicSystem = new PhysicSystem();

        initialize();
        onStart();
        updateLists();
        System.out.println(gameObjects);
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


    protected void loadAudioFiles(Path path) {
        try (Stream<Path> paths = Files.walk(path)) {
            paths.filter(Files::isRegularFile).forEach(file -> SoundSystem.addAudioFile(file.toFile()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void playSound(String sound) {
        SoundSystem.playSound(sound);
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

    public void switchScene(String sceneName) {
        Engine.switchScene(sceneName);
    }

}