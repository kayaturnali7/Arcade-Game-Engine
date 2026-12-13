package engine.core;

import javax.swing.JFrame;

import engine.systems.Scene;
import engine.systems.SceneManager;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;


public class Engine extends Canvas implements Runnable {

    private final SceneManager sceneManager;

    public static int CURRENT_FPS;
    public static final int FPS = 60;

    private final JFrame frame;

    public Engine(Scene... scenes) {
        sceneManager = new SceneManager(scenes);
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

        Thread runLoop = new Thread(this);
        runLoop.start();
    }

    @Override
    public void run() {
        this.createBufferStrategy(2);
        BufferStrategy bs = this.getBufferStrategy();

        long lastTime = System.nanoTime();
        long lastTimer = System.currentTimeMillis();

        double ns = (double) 1_000_000_000 / FPS;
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
                System.out.println("FPS: " + CURRENT_FPS);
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
}