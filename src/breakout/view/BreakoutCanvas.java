package breakout.view;

import breakout.model.*;

import javax.swing.*;
import java.awt.*;

public class BreakoutCanvas extends JPanel {

    private final GameModel model;
    private int highScore = 0;
    private String message = "Press SPACE to start";

    public void setMessage(String message) {
        this.message = message;
        repaint();
    }

    public void setHighScore(int highScore) {
        this.highScore = highScore;
        repaint();
    }

    public BreakoutCanvas(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(
                GameConstants.WIDTH,
                GameConstants.HEIGHT
        ));
        setBackground(Color.BLACK);
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawStatus(g);
    }

    private void drawBricks(Graphics g) {
        Color[] colors = {
                new Color(255, 40, 120),
                new Color(180, 50, 255),
                new Color(40, 150, 255),
                new Color(0, 255, 200),
                new Color(180, 255, 40)
        };

        int rowHeight = GameConstants.BRICK_HEIGHT
                + GameConstants.BRICK_GAP;

        for (Brick brick : model.getBricks()) {
            int row = (brick.getY() - GameConstants.BRICK_START_Y)
                    / rowHeight;

            if (brick.isDamaged()) {
                g.setColor(Color.GRAY);
            } else {
                g.setColor(colors[row % colors.length]);
            }

            g.fillRect(
                    brick.getX(),
                    brick.getY(),
                    GameConstants.BRICK_WIDTH,
                    GameConstants.BRICK_HEIGHT
            );
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(new Color(40, 140, 255));

        g.fillRect(
                model.getPaddle().getX(),
                model.getPaddle().getY(),
                GameConstants.PADDLE_WIDTH,
                GameConstants.PADDLE_HEIGHT
        );
    }

    private void drawBall(Graphics g) {
        g.setColor(new Color(40, 140, 255));

        g.fillOval(
                (int) model.getBall().getX(),
                (int) model.getBall().getY(),
                GameConstants.BALL_SIZE,
                GameConstants.BALL_SIZE
        );
    }


    private void drawStatus(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));

        g.drawString("Score: " + model.getScore(), 20, 25);
        g.drawString("Lives: " + model.getLives(), 680, 25);
        g.drawString("High Score: " + highScore, 330, 25);

        g.setFont(new Font("Arial", Font.BOLD, 28));

        FontMetrics metrics = g.getFontMetrics();

        int messageWidth = metrics.stringWidth(message);
        int messageX = (GameConstants.WIDTH - messageWidth) / 2;
        int messageY = GameConstants.HEIGHT / 2;

        g.drawString(message, messageX, messageY);
    }
}