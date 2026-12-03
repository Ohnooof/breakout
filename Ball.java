package breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import utilities.GDV5;

public class Ball extends Rectangle {
    private int dx;
    private int dy;

    public Ball(int size) {
        super(0, 0, size, size);
        reset();
    }

    public void update() {
        x += dx;
        y += dy;

        if (x <= 0) {
            x = 0;
            dx = -dx;
        } else if (x + width >= GDV5.getMaxWindowX()) {
            x = GDV5.getMaxWindowX() - width;
            dx = -dx;
        }

        if (y <= 0) {
            y = 0;
            dy = -dy;
        }

        if (y >= GDV5.getMaxWindowY()) {
            reset();
        }
    }

    public void reset() {
        x = GDV5.getMaxWindowX() / 2 - width / 2;
        y = GDV5.getMaxWindowY() / 2;
        dx = 5;
        dy = 5;
    }

    public void draw(Graphics2D win) {
        win.setColor(Color.WHITE);
        win.fillOval(x, y, width, height);
    }

    public int getDx() {
        return dx;
    }

    public void setDx(int dx) {
        this.dx = dx;
    }

    public int getDy() {
        return dy;
    }

    public void setDy(int dy) {
        this.dy = dy;
    }
}