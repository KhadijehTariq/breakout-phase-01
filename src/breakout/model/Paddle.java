package breakout.model;

public class Paddle {

    private int x;
    private final int y;

    public Paddle() {
        x = (GameConstants.WIDTH - GameConstants.PADDLE_WIDTH) / 2;
        y = GameConstants.PADDLE_Y;
    }

    public void moveLeft() {
        x -= GameConstants.PADDLE_SPEED;

        if (x < 0) {
            x = 0;
        }
    }

    public void moveRight() {
        x += GameConstants.PADDLE_SPEED;

        int maxX = GameConstants.WIDTH - GameConstants.PADDLE_WIDTH;

        if (x > maxX) {
            x = maxX;
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

