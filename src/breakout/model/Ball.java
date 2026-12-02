package breakout.model;

public class Ball {

    private double x;
    private double y;

    private double vx;
    private double vy;

    public Ball(Paddle paddle) {
        x = paddle.getX()
                + (GameConstants.PADDLE_WIDTH - GameConstants.BALL_SIZE) / 2.0;
        y = GameConstants.PADDLE_Y - GameConstants.BALL_SIZE;

        vx = 0;
        vy = 0;
    }

    public void move() {
        x += vx;
        y += vy;
    }

    public void launch() {
        vx = 0;
        vy = -GameConstants.BALL_SPEED;
    }

    public void reverseX() {
        vx = -vx;
    }

    public void reverseY() {
        vy = -vy;
    }

    public void bounceOffPaddle(double paddleCenter) {

        double ballCenter = x + GameConstants.BALL_SIZE / 2.0;

        double offset = (ballCenter - paddleCenter)
                / (GameConstants.PADDLE_WIDTH / 2.0);

        offset = Math.max(-1, Math.min(1, offset));

        double angle = Math.toRadians(
                offset * GameConstants.MAX_BOUNCE_ANGLE
        );

        vx = GameConstants.BALL_SPEED * Math.sin(angle);
        vy = -GameConstants.BALL_SPEED * Math.cos(angle);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getVy() {
        return vy;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void stop() {
        vx = 0;
        vy = 0;
    }
}

