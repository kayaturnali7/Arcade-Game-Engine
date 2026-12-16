package objects;

import core.Engine;

import java.awt.Graphics2D;

public class Timer {

    private final double length;

    public double tick;
    private boolean finished = false;
    private boolean started = false;

    public Timer(double lengthSeconds, boolean started) {
        length = (lengthSeconds * 100) * 60;
        this.started = started;
        tick = length;
    }

    public void update(){
        if (!started) return;

        if (tick <= 0 ) {
            finished = true;
            started = false;
        } else {
            tick -= Engine.TICK;

        }
    }

    public void start(){
        started = true;
        finished = false;
    }

    public void restart() {
        tick = length;
        start();
    }

    public double getLength() {
        return (length / 100) / 60;
    }

    public boolean isFinished() {
        return finished;
    }
}
