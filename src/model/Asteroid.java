package src.model;

public class Asteroid implements Runnable {
    public double x, y, vx, vy, radius;
    private volatile boolean alive = true;
    private Thread thread;
    private final GameModel model;

    public Asteroid(double x, double y, double vx, double vy, double radius, GameModel model) {
        this.x = x; this.y = y; this.vx = vx; this.vy = vy; this.radius = radius;
        this.model = model;
    }

    public void start() {
        thread = new Thread(this);
        thread.start();
    }

    public void destroy() { alive = false; }

    @Override
    public void run() {
        try {
            while (alive) {
                x += vx;
                y += vy;
                model.checkAsteroidCollisions(this);
                Thread.sleep(16);
            }
        } catch (InterruptedException ignored) {}
    }
}
