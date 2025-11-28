package src.view;
import src.model.*;
import javax.swing.*;
import java.awt.*;

public class GameView extends JPanel {
    private final GameModel model;

    public GameView(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(model.width, model.height));
        setBackground(Color.BLACK);
        setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        if (!model.isGameOver) {
            g2.setColor(Color.CYAN);
            drawShip(g2, model.ship);
        }

        g2.setColor(Color.YELLOW);
        for (Bullet b : model.bullets)
            g2.fillOval((int)b.x - 4, (int)b.y - 4, 8, 8);

        g2.setColor(Color.GRAY);
        for (Asteroid a : model.asteroids)
            g2.fillOval((int)(a.x - a.radius), (int)(a.y - a.radius),
                        (int)(a.radius * 2), (int)(a.radius * 2));

        if (model.isGameOver) {
            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.BOLD, 48));
            g2.drawString("GAME OVER", model.width / 2 - 150, model.height / 2);
            
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.PLAIN, 24));
            g2.drawString("Presiona R para reiniciar", model.width / 2 - 150, model.height / 2 + 50);
        }
    }

    private void drawShip(Graphics2D g2, Ship ship) {
        // Guardar transformación original
        var oldTransform = g2.getTransform();
        
        // Trasladar al centro de la nave y rotar
        g2.translate(ship.x, ship.y);
        g2.rotate(ship.angle);
        
        // Dibujar flecha (triángulo apuntando a la derecha)
        int[] xPoints = {(int)ship.size, -(int)ship.size, -(int)ship.size};
        int[] yPoints = {0, (int)ship.size/2, -(int)ship.size/2};
        g2.fillPolygon(xPoints, yPoints, 3);
        
        // Restaurar transformación
        g2.setTransform(oldTransform);
    }
}
