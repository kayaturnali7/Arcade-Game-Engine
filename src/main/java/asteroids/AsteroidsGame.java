package asteroids;

import engine.core.Engine;
import asteroids.scenes.*;
import engine.systems.SoundSystem;

public class AsteroidsGame {
    static void main(){
        new SoundSystem();
        new Engine(new GameScene(), new MenuScene());
    }
}
