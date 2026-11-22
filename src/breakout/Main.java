package breakout;

import breakout.model.GameModel;
import breakout.view.BreakoutCanvas;
import breakout.controller.GameEngine;

import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Breakout Game");

        GameModel model = new GameModel();
        BreakoutCanvas canvas = new BreakoutCanvas(model);

        new GameEngine(model, canvas);

        frame.add(canvas);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
