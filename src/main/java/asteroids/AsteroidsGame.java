package asteroids;

import engine.core.Engine;
import engine.systems.Scene;
import asteroids.scenes.*;

public class AsteroidsGame {
    static void main(){
        Scene[] scenes = {new GameScene(), new MenuScene()};
        new Engine(scenes);
    }
}
