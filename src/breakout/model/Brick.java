package breakout.model;

public class Brick {
    private final int x;
    private final int y;
    private int hitsRemaining = 2;

    public Brick(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean hit() {
        hitsRemaining--;
        return hitsRemaining <= 0;
    }

    public boolean isDamaged() {
        return hitsRemaining == 1;
    }
}

