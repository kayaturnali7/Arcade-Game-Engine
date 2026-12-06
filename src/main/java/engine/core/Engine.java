package engine.core;

import javax.swing.JFrame;

import engine.systems.Scene;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferStrategy;
import java.util.HashMap;
import java.util.Map;

public class Engine extends Canvas implements Runnable {

    private static final Map<String, Scene> scenes = new HashMap<>();
    private static Scene currentScene;

    public static int CURRENT_FPS;
    public static final int FPS = 60;

    private final JFrame frame;

    public Engine(Scene[] scenes) {
        Input input = new Input();
        this.addMouseListener(input);
        this.addKeyListener(input);

        frame = new JFrame();
        currentScene = scenes[0];

        for (Scene scene : scenes){
            Engine.scenes.put(scene.title, scene);
        }

        this.setPreferredSize(currentScene.dimension);
        this.setFocusable(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        frame.setTitle(currentScene.title);
        frame.add(this);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        Thread runLoop = new Thread(this);
        runLoop.start();
    }

    @Override
    public void run() {
        this.createBufferStrategy(2);
        BufferStrategy bs = this.getBufferStrategy();

        long lastTime = System.nanoTime();
        long lastTimer = System.currentTimeMillis();

        double ns = (double) 1000000000 / FPS;
        double delta = 0;
        int frames = 0;

        while(true) {
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;

            while (delta >= 1) {

                currentScene.update();
                frame.setTitle(currentScene.title);

                delta--;
            }

            render(bs);
            frames++;

            while (System.currentTimeMillis() - lastTimer > 1000) {
                CURRENT_FPS = frames;
                lastTimer += 1000;
                frames = 0;
            }
        }
    }

    private void render(BufferStrategy bs){
        Graphics2D g2d = (Graphics2D) bs.getDrawGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, this.getWidth(), this.getHeight());

        // Render here
        currentScene.render(g2d);

        g2d.dispose();
        bs.show();
    }

    public static void switchScene(String sceneName){
        currentScene = scenes.get(sceneName);
    }


}