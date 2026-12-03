package breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Brick extends Rectangle {
    private boolean active;
    private Color color;

    public Brick(int x, int y, int width, int height, Color color) {
        super(x, y, width, height);
        this.color = color;
        this.active = true;
    }

    public void draw(Graphics2D win) {
        if (!active) {
            return;
        }
        win.setColor(color);
        win.fill(this);
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}