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


public class Window extends Canvas implements Runnable {

    private SceneManager sceneManager;
    private final JFrame frame;

    public static int CURRENT_FPS;

    public static final int TICK_RATE = 60;
    public static final int FPS = TICK_RATE;

    public Window() {
        SoundSystem.loadSounds();

        File sceneFolder = new File("src\\scenes");
        if (!sceneFolder.exists()) {
            System.out.println();
            System.out.println("Cannot find scenes folder.");
            System.out.println("Make sure you have a folder named 'scenes' in the src directory.");
            System.exit(0);
        }

        File[] scenes = sceneFolder.listFiles();
        if (scenes == null) {
            System.out.println();
            System.out.println("'scenes' folder does not exist.");
            System.exit(0);
        }

        loadScenes(scenes);
        Scene currentScene = sceneManager.getCurrentScene();

        Input input = new Input();
        this.addMouseListener(input);
        this.addKeyListener(input);
        this.setPreferredSize(currentScene.dimension);
        this.setFocusable(true);

        frame = new JFrame();



        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        frame.setTitle(currentScene.title);
        frame.add(this);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);


    }

    @Override
    public void run() {
        this.createBufferStrategy(2);
        BufferStrategy bs = this.getBufferStrategy();

        long lastTime = System.nanoTime();
        long lastTimer = System.currentTimeMillis();

        double ns = (double) 1_000_000_000 / TICK_RATE;
        double delta = 0;
        int frames = 0;

        while(true) {

            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;

            while (delta >= 1) {
                sceneManager.update();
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

        Color bgColor = sceneManager.getCurrentScene().bgColor;

        g2d.setColor(bgColor);
        g2d.fillRect(0, 0, this.getWidth(), this.getHeight());

        sceneManager.render(g2d);

        g2d.dispose();
        bs.show();
    }

    private void loadScenes(File[] files) {
        int len = files.length;

        Scene[] scenes = new Scene[len];

        for (int i = 0; i<len; i++) {
            try {
                String className = files[i].getName();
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
}