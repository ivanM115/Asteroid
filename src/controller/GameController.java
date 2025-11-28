package src.controller;

import src.model.*;
import src.view.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Random;

public class GameController {
    private final GameModel model;
    private final GameView view;
    private Timer gameLoop;
    private Timer spawner;
    private final Random rng = new Random();

    public GameController(GameModel m, GameView v) {
        this.model = m;
        this.view = v;

        // Bucle principal del juego (~60 FPS)
        gameLoop = new Timer(16, e -> {
            model.ship.update();
            model.updateBullets();
            model.checkBulletAsteroidCollisions();
            model.checkShipAsteroidCollision();

            if (model.isGameOver) {
                gameLoop.stop();
                spawner.stop();
                for (Asteroid a : model.asteroids) a.destroy();
            }

            view.repaint();
        });

        // Spawner de asteroides cada segundo
        spawner = new Timer(1000, e -> spawnAsteroid());

        setupKeys();
    }

    public void start() {
        gameLoop.start();
        spawner.start();
    }

    private void setupKeys() {
        // Rotación con A/D
        bindKey("pressed A", KeyStroke.getKeyStroke("A"), () -> model.ship.rotatingLeft = true);
        bindKey("released A", KeyStroke.getKeyStroke("released A"), () -> model.ship.rotatingLeft = false);
        
        bindKey("pressed D", KeyStroke.getKeyStroke("D"), () -> model.ship.rotatingRight = true);
        bindKey("released D", KeyStroke.getKeyStroke("released D"), () -> model.ship.rotatingRight = false);

        // Aceleración con W
        bindKey("pressed W", KeyStroke.getKeyStroke("W"), () -> model.ship.thrusting = true);
        bindKey("released W", KeyStroke.getKeyStroke("released W"), () -> model.ship.thrusting = false);

        // Disparo con espacio
        bindKey("pressed SPACE", KeyStroke.getKeyStroke("SPACE"), () -> {
            // Disparar en la dirección que apunta la nave
            double dirX = Math.cos(model.ship.angle);
            double dirY = Math.sin(model.ship.angle);
            double speed = 8.0;
            Bullet b = new Bullet(model.ship.x, model.ship.y, dirX * speed, dirY * speed);
            model.addBullet(b);
        });

        // Reiniciar con R
        bindKey("pressed R", KeyStroke.getKeyStroke("R"), () -> {
            if (model.isGameOver) {
                restart();
            }
        });
    }

    public void restart() {
        model.reset();
        gameLoop.start();
        spawner.start();
    }

    private void bindKey(String name, KeyStroke key, Runnable action) {
        view.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(key, name);
        view.getActionMap().put(name, new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { action.run(); }
        });
    }

    private void spawnAsteroid() {
    double x, y;
    double safeDistance = 100; // distancia mínima al ship
    int attempts = 0;

    do {
        x = rng.nextInt(model.width);
        y = rng.nextInt(model.height);
        double dx = x - model.ship.x;
        double dy = y - model.ship.y;
        double dist2 = dx * dx + dy * dy;
        if (dist2 >= safeDistance * safeDistance) break;
        attempts++;
    } while (attempts < 10); // máximo 10 intentos

    double vx = rng.nextDouble() * 4 - 2;
    double vy = rng.nextDouble() * 4 - 2;
    double r = 20 + rng.nextInt(20);

    model.addAsteroid(new Asteroid(x, y, vx, vy, r, model));
}

}