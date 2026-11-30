package engine.systems;

import java.awt.Color;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.stream.Stream;
import javax.sound.sampled.Clip;

import engine.actors.Drawable;
import engine.actors.PhysicObject;
import engine.actors.GameObject;

import java.awt.Dimension;

public abstract class Scene {

    public String title;
    public Dimension dimension = new Dimension();
    public Color bgColor;

    protected final ArrayList<GameObject> gameObjects = new ArrayList<>();
    private final ArrayList<GameObject> pendingGameObjects = new ArrayList<>();

    protected final ArrayList<PhysicObject> physicObjects = new ArrayList<>();
    private final ArrayList<PhysicObject> pendingPhysicObjects = new ArrayList<>();

    protected final ArrayList<Drawable> drawables = new ArrayList<>();
    private final ArrayList<Drawable> pendingDrawables = new ArrayList<>();

    public Scene(){
        initialize();
        onStart();
        updateLists();
    }

    private void updateLists() {
        if(!pendingGameObjects.isEmpty()){
            gameObjects.addAll(pendingGameObjects);
            pendingGameObjects.clear();
        }

          if(!pendingDrawables.isEmpty()){
            drawables.addAll(pendingDrawables);
            pendingDrawables.clear();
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
    }

    protected abstract void onUpdate();
    protected abstract void onStart();
    protected abstract void initialize();

    public void instantiate(GameObject object){
        pendingGameObjects.add(object);
        if (object instanceof Drawable){
            pendingDrawables.add((Drawable) object);
        }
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

    public Clip getSound(String sound) {
        return SoundSystem.getSound(sound);
    }
    public ArrayList<GameObject> getGameObjects(){return gameObjects;}
    public ArrayList<PhysicObject> getPhysicObjects(){return physicObjects;}
    public ArrayList<Drawable> getDrawables(){return drawables;}

    public void setDimension(int width, int height){
        dimension.setSize(width, height);
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setBgColor(Color color){
        this.bgColor = color;
    }
}