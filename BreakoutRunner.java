package breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import utilities.GDV5;

public class BreakoutRunner extends GDV5 {
    private Paddle paddle;
    private Ball ball;
    private Brick[][] bricks;

    private int rows = 5;
    private int cols = 10;
    private int brickWidth = 100;
    private int brickHeight = 25;
    private int brickGap = 12;

    public BreakoutRunner() {
        super();

        paddle = new Paddle(GDV5.getMaxWindowX() / 2 - 60, GDV5.getMaxWindowY() - 70, 120, 18);
        ball = new Ball(14);
        initBricks();
    }

    private void initBricks() {
        bricks = new Brick[rows][cols];
        Color[] rowColors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN};

        int totalGridWidth = cols * brickWidth + (cols - 1) * brickGap;
        int startX = (GDV5.getMaxWindowX() - totalGridWidth) / 2;
        int startY = 80;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int x = startX + c * (brickWidth + brickGap);
                int y = startY + r * (brickHeight + brickGap);
                bricks[r][c] = new Brick(x, y, brickWidth, brickHeight, rowColors[r]);
            }
        }
    }

    @Override
    public void update() {
        paddle.update();
        ball.update();

        if (ball.intersects(paddle) && ball.getDy() > 0) {
            ball.setDy(-ball.getDy());
            int paddleCenter = paddle.x + paddle.width / 2;
            int ballCenter = ball.x + ball.width / 2;
            int offset = (ballCenter - paddleCenter) / 10;
            ball.setDx(ball.getDx() + offset);
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Brick brick = bricks[r][c];
                if (brick.isActive() && brick.intersects(ball)) {
                    brick.setActive(false);

                    int dir = GDV5.collisionDirection(brick, ball, ball.getDx(), ball.getDy());
                    if (dir == 1 || dir == 3) {
                        ball.setDy(-ball.getDy());
                    } else {
                        ball.setDx(-ball.getDx());
                    }
                    return;
                }
            }
        }
    }

    @Override
    public void draw(Graphics2D win) {
        paddle.draw(win);
        ball.draw(win);

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                bricks[r][c].draw(win);
            }
        }
    }

    public static void main(String[] args) {
        BreakoutRunner game = new BreakoutRunner();
        game.start();
    }
}