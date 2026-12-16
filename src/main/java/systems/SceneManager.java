package systems;

import java.awt.Graphics2D;
import java.util.HashMap;
import java.util.Map;

public class SceneManager {

    private final Map<String, Scene> scenes = new HashMap<>();
    private Scene currentScene;

    public SceneManager(Scene[] scenes){
        for (Scene scene : scenes) {
            this.scenes.put(scene.title, scene);
            scene.setSceneManager(this);
        }
        currentScene = scenes[0];

    }

    public void update(double delta){
        currentScene.update(delta);
    }

    public void render(Graphics2D g2d) {
        currentScene.render(g2d);
    }

    public Scene getCurrentScene() {
        return currentScene;
    }
}
