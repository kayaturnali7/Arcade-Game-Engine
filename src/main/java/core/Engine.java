package core;

import javax.swing.JFrame;

import systems.Scene;
import systems.SceneManager;
import systems.SoundSystem;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.io.File;
import java.lang.reflect.InvocationTargetException;

public class Engine extends Canvas implements Runnable {

    private SceneManager sceneManager;
    private JFrame window;

    public static final int TICK = 60;
    public static final double DT = 1.0 / TICK;
    private static int FPS = 0;

    @Override
    public void run() {
        this.createBufferStrategy(2);
        BufferStrategy bs = this.getBufferStrategy();

        long lastTime = System.nanoTime();
        long lastTimer = System.currentTimeMillis();

        double ns = (double) 1_000_000_000 / TICK;
        double delta = 0;
        int frames = 0;

        while(true) {

            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;


            while (delta >= 1) {
                sceneManager.update(DT);
                delta--;

            }

            render(bs);

            frames++;

            while (System.currentTimeMillis() - lastTimer > 1000) {
                FPS = frames;
                lastTimer += 1000;
                frames = 0;
            }
        }
    }

    private void render(BufferStrategy bs){
        Graphics2D g2d = (Graphics2D) bs.getDrawGraphics();

        Color bgColor = sceneManager.getCurrentScene().bgColor;

        g2d.setColor(bgColor);
        g2d.fillRect(0, 0, this.getWidth(), this.getHeight());

        sceneManager.render(g2d);

        g2d.dispose();
        bs.show();
    }

    public void load() {
        Input input = new Input();
        this.addMouseListener(input);
        this.addKeyListener(input);
        this.addMouseMotionListener(input);
        this.addMouseWheelListener(input);

        window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);

        Scene currentScene = sceneManager.getCurrentScene();
        this.setPreferredSize(currentScene.dimension);
        this.setFocusable(true);
        window.setTitle(currentScene.title);
        window.add(this);

        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    public void loadSounds(String path) {
        SoundSystem.loadSounds(path);
    }

    public void loadScenes(String path) {
        File sceneFolder = new File(path);

        if (!sceneFolder.exists()) {
            System.out.println("Cannot find scenes folder.");
            System.out.println("Make sure you have the correct path.");
            System.exit(0);
        }

        File[] scenesList = sceneFolder.listFiles();
        if (scenesList == null) {
            System.out.println("Scenes folder does not exist.");
            System.exit(0);
        }

        int len = scenesList.length;
        Scene[] scenes = new Scene[len];

        for (int i = 0; i<len; i++) {
            try {
                String className = scenesList[i].getName();
                int p = className.indexOf(".");

                className = className.substring(0,p);
                className = "scenes." + className;

                Scene scene = (Scene) Class.forName(className).getDeclaredConstructor().newInstance();

                scenes[i] = scene;

            } catch (InstantiationException | IllegalAccessException | IllegalArgumentException |
                     InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        sceneManager = new SceneManager(scenes);
    }

    public void start() {
        Thread runLoop = new Thread(this);
        runLoop.start();
    }

    public int getFPS() {
        return FPS;
    }
}