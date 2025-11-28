package src;

import javax.swing.*;
import src.model.*;
import src.view.*;
import src.controller.*;

public class AsteroidsApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameModel model = new GameModel(900, 600);
            GameView view = new GameView(model);
            GameController controller = new GameController(model, view);

            JFrame frame = new JFrame("Asteroids MVC");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(view);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            controller.start();
        });
    }
}
