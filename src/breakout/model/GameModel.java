package breakout.model;

import java.util.ArrayList;
import java.util.List;

public class GameModel {
    private Paddle paddle;
    private Ball ball;
    private final List<Brick> bricks;

    private int score;
    private int lives;

    public GameModel() {
        paddle = new Paddle();
        ball = new Ball(paddle);
        bricks = new ArrayList<>();

        score = 0;
        lives = GameConstants.INITIAL_LIVES;

        createBricks();
    }

    private void createBricks() {
        for (int row = 0; row < GameConstants.BRICK_ROWS; row++) {
            for (int col = 0; col < GameConstants.BRICK_COLUMNS; col++) {

                int x = GameConstants.BRICK_START_X
                        + col * (GameConstants.BRICK_WIDTH + GameConstants.BRICK_GAP);

                int y = GameConstants.BRICK_START_Y
                        + row * (GameConstants.BRICK_HEIGHT + GameConstants.BRICK_GAP);

                bricks.add(new Brick(x, y));
            }
        }
    }

    public Paddle getPaddle() {
        return paddle;
    }

    public Ball getBall() {
        return ball;
    }

    public List<Brick> getBricks() {
        return bricks;
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public void hitBrick(Brick brick) {
        if (brick.hit()) {
            if (bricks.remove(brick)) {
                score += GameConstants.BRICK_SCORE;
            }
        }
    }

    public void loseLife() {
        lives--;
    }

    public boolean isGameWon() {
        return bricks.isEmpty();
    }

    public boolean isGameOver() {
        return lives <= 0;
    }

    public void reset() {
        score = 0;
        lives = GameConstants.INITIAL_LIVES;

        bricks.clear();
        createBricks();

        paddle = new Paddle();
        ball = new Ball(paddle);
    }
}

