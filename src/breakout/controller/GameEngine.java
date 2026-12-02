package breakout.controller;

import breakout.model.*;
import breakout.view.BreakoutCanvas;

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

import breakout.storage.FileScoreStorage;

import breakout.storage.HighScoreStorage;
import breakout.storage.InMemoryScoreStorage;

public class GameEngine {

    private final GameModel model;
    private final BreakoutCanvas canvas;

    private GameState state = GameState.READY;

    private boolean leftPressed = false;
    private boolean rightPressed = false;

    private HighScoreStorage scoreStorage;
    private int highScore;

    public GameEngine(GameModel model, BreakoutCanvas canvas) {
        this.model = model;
        this.canvas = canvas;

        scoreStorage = new InMemoryScoreStorage();
        highScore = scoreStorage.loadHighScore();

        canvas.setHighScore(highScore);

        setupKeyBindings();

        Timer timer = new Timer(1000 / 60, e -> update());
        timer.start();

        bindKey("pressed S", "storage", this::switchStorage);
    }

    private void setupKeyBindings() {

        bindKey("LEFT", "leftPressed",
                () -> leftPressed = true);

        bindKey("released LEFT", "leftReleased",
                () -> leftPressed = false);

        bindKey("RIGHT", "rightPressed",
                () -> rightPressed = true);

        bindKey("released RIGHT", "rightReleased",
                () -> rightPressed = false);

        bindKey("pressed SPACE", "launch",
                this::launchBall);

        bindKey("pressed P", "pause",
                this::togglePause);

        bindKey("pressed R", "restart", this::restartGame);
    }

    private void bindKey(String key, String name, Runnable action) {
        canvas.getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(key), name);

        canvas.getActionMap().put(name, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    private void launchBall() {
        if (state == GameState.READY) {
            model.getBall().launch();
            state = GameState.RUNNING;
            canvas.setMessage("");
        }
    }

    private void togglePause() {

        if (state == GameState.RUNNING) {
            state = GameState.PAUSED;
            canvas.setMessage("PAUSED");

        } else if (state == GameState.PAUSED) {
            state = GameState.RUNNING;
            canvas.setMessage("");
        }
    }

    private void restartGame() {

        model.reset();
        state = GameState.READY;

        leftPressed = false;
        rightPressed = false;

        canvas.setMessage("Press SPACE to start");
        canvas.repaint();
    }

    private void handleWallCollisions() {
        Ball ball = model.getBall();

        if (ball.getX() <= 0) {
            ball.setPosition(0, ball.getY());
            ball.reverseX();
        }

        if (ball.getX() + GameConstants.BALL_SIZE >= GameConstants.WIDTH) {
            ball.setPosition(
                    GameConstants.WIDTH - GameConstants.BALL_SIZE,
                    ball.getY()
            );
            ball.reverseX();
        }

        if (ball.getY() <= 0) {
            ball.setPosition(ball.getX(), 0);
            ball.reverseY();
        }
    }

    private void handlePaddleCollision() {
        Ball ball = model.getBall();
        Paddle paddle = model.getPaddle();

        double ballRight = ball.getX() + GameConstants.BALL_SIZE;
        double ballBottom = ball.getY() + GameConstants.BALL_SIZE;

        boolean overlapX =
                ballRight > paddle.getX() &&
                        ball.getX() < paddle.getX() + GameConstants.PADDLE_WIDTH;

        boolean overlapY =
                ballBottom >= paddle.getY() &&
                        ball.getY() < paddle.getY() + GameConstants.PADDLE_HEIGHT;

        if (ball.getVy() > 0 && overlapX && overlapY) {

            ball.setPosition(
                    ball.getX(),
                    GameConstants.PADDLE_Y - GameConstants.BALL_SIZE
            );

            double paddleCenter =
                    paddle.getX() + GameConstants.PADDLE_WIDTH / 2.0;

            ball.bounceOffPaddle(paddleCenter);
        }
    }

    private void handleBrickCollisions() {

        Ball ball = model.getBall();

        double ballRight = ball.getX() + GameConstants.BALL_SIZE;
        double ballBottom = ball.getY() + GameConstants.BALL_SIZE;

        for (Brick brick : new ArrayList<>(model.getBricks())) {

            double brickRight = brick.getX() + GameConstants.BRICK_WIDTH;
            double brickBottom = brick.getY() + GameConstants.BRICK_HEIGHT;

            double overlapX = Math.min(ballRight, brickRight)
                    - Math.max(ball.getX(), brick.getX());

            double overlapY = Math.min(ballBottom, brickBottom)
                    - Math.max(ball.getY(), brick.getY());

            if (overlapX > 0 && overlapY > 0) {

                if (overlapX < overlapY) {
                    ball.reverseX();

                    if (ball.getX() < brick.getX()) {
                        ball.setPosition(brick.getX() - GameConstants.BALL_SIZE, ball.getY());
                    } else {
                        ball.setPosition(brickRight, ball.getY());
                    }

                } else {
                    ball.reverseY();

                    if (ball.getY() < brick.getY()) {
                        ball.setPosition(ball.getX(), brick.getY() - GameConstants.BALL_SIZE);
                    } else {
                        ball.setPosition(ball.getX(), brickBottom);
                    }
                }

                model.hitBrick(brick);

                if (model.getScore() > highScore) {
                    highScore = model.getScore();
                    scoreStorage.saveHighScore(highScore);
                    canvas.setHighScore(highScore);
                }

                break;
            }
        }
    }

    private void switchStorage() {

        Object[] options = {"In Memory", "File"};

        int choice = JOptionPane.showOptionDialog(
                canvas,
                "Choose high score storage method:",
                "Storage Settings",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            scoreStorage = new InMemoryScoreStorage();

        } else if (choice == 1) {
            scoreStorage = new FileScoreStorage();

        } else {
            return;
        }

        int savedScore = scoreStorage.loadHighScore();

        highScore = Math.max(highScore, savedScore);

        scoreStorage.saveHighScore(highScore);

        canvas.setHighScore(highScore);
        canvas.repaint();
    }

    private void update() {

        if (state == GameState.READY ||
                state == GameState.RUNNING) {

            if (leftPressed) {
                model.getPaddle().moveLeft();
            }

            if (rightPressed) {
                model.getPaddle().moveRight();
            }
        }

        if (state == GameState.READY) {

            model.getBall().setPosition(
                    model.getPaddle().getX()
                            + (GameConstants.PADDLE_WIDTH - GameConstants.BALL_SIZE) / 2.0,
                    GameConstants.PADDLE_Y - GameConstants.BALL_SIZE
            );
        }

        if (state == GameState.RUNNING) {

            model.getBall().move();

            handleWallCollisions();
            handlePaddleCollision();
            handleBrickCollisions();

            checkVictory();

            if (state == GameState.RUNNING &&
                    model.getBall().getY() + GameConstants.BALL_SIZE
                            > GameConstants.HEIGHT) {

                handleBallLost();
            }
        }

        canvas.repaint();
    }

    private void handleBallLost() {

        model.loseLife();

        if (model.isGameOver()) {

            state = GameState.GAME_OVER;
            canvas.setMessage("Oops! Try Again!");

        } else {

            model.getBall().stop();

            model.getBall().setPosition(
                    model.getPaddle().getX()
                            + (GameConstants.PADDLE_WIDTH - GameConstants.BALL_SIZE) / 2.0,
                    GameConstants.PADDLE_Y - GameConstants.BALL_SIZE
            );

            state = GameState.READY;
            canvas.setMessage("Life lost! Press SPACE");
        }
    }

    private void checkVictory() {

        if (model.isGameWon()) {

            state = GameState.VICTORY;
            canvas.setMessage("Amazing! You Won!");
        }
    }
}
