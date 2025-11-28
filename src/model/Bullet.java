package src.model;

public class Bullet {
    public double x, y, vx, vy;
    public final double radius = 4;

    public Bullet(double x, double y, double vx, double vy) {
        this.x = x; this.y = y; this.vx = vx; this.vy = vy;
    }

    public void update() {
        x += vx;
        y += vy;
    }
}
