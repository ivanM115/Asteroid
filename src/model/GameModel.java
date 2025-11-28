package src.model;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class GameModel {
    public final int width, height;
    public final Ship ship;
    public final List<Bullet> bullets = new CopyOnWriteArrayList<>();
    public final List<Asteroid> asteroids = new CopyOnWriteArrayList<>();
    public boolean isGameOver = false;

    public GameModel(int w, int h) {
        width = w; height = h;
        ship = new Ship(w / 2.0, h / 2.0,w, h);
    }

    public void addBullet(Bullet b) { bullets.add(b); }
    public void addAsteroid(Asteroid a) { asteroids.add(a); a.start(); }

    public void updateBullets() {
        for (Bullet b : bullets) {
            b.update();
            if (b.x < 0 || b.x > width || b.y < 0 || b.y > height)
                bullets.remove(b);
        }
    }

    public void checkBulletAsteroidCollisions() {
        for (Bullet b : bullets) {
            for (Asteroid a : asteroids) {
                double dx = a.x - b.x;
                double dy = a.y - b.y;
                double dist2 = dx*dx + dy*dy;
                double minDist = a.radius + b.radius;
                if (dist2 <= minDist * minDist) {
                    bullets.remove(b);
                    a.destroy();
                    asteroids.remove(a);
                    break;
                }
            }
        }
    }

    public void checkShipAsteroidCollision() {
        for (Asteroid a : asteroids) {
            double dx = a.x - ship.x;
            double dy = a.y - ship.y;
            double dist2 = dx*dx + dy*dy;
            double minDist = a.radius + ship.size;
            if (dist2 <= minDist * minDist) {
                isGameOver = true;
                break;
            }
        }
    }

    public void reset() {
        isGameOver = false;
        bullets.clear();
        for (Asteroid a : asteroids) a.destroy();
        asteroids.clear();
        ship.x = width / 2.0;
        ship.y = height / 2.0;
        ship.vx = 0;
        ship.vy = 0;
        ship.angle = -Math.PI / 2;
        ship.rotatingLeft = false;
        ship.rotatingRight = false;
        ship.thrusting = false;
    }

    public void checkAsteroidCollisions(Asteroid a) {
        if (a.x - a.radius < 0) { a.x = a.radius; a.vx = -a.vx; }
        if (a.x + a.radius > width) { a.x = width - a.radius; a.vx = -a.vx; }
        if (a.y - a.radius < 0) { a.y = a.radius; a.vy = -a.vy; }
        if (a.y + a.radius > height) { a.y = height - a.radius; a.vy = -a.vy; }

        for (Asteroid other : asteroids) {
            if (other == a) continue;
            double dx = other.x - a.x;
            double dy = other.y - a.y;
            double dist = Math.sqrt(dx*dx + dy*dy);
            double minDist = a.radius + other.radius;
            if (dist < minDist) {
                double overlap = minDist - dist;
                double nx = dx / dist;
                double ny = dy / dist;
                a.x -= nx * overlap / 2;
                a.y -= ny * overlap / 2;
                other.x += nx * overlap / 2;
                other.y += ny * overlap / 2;

                double tempVx = a.vx;
                double tempVy = a.vy;
                a.vx = other.vx;
                a.vy = other.vy;
                other.vx = tempVx;
                other.vy = tempVy;
            }
        }
    }
}