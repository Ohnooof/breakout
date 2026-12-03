package breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import utilities.GDV5;

public class Paddle extends Rectangle {
    private int speed = 9;

    public Paddle(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    public void update() {
        if (GDV5.KeysPressed[KeyEvent.VK_LEFT] || GDV5.KeysPressed[KeyEvent.VK_A]) {
            x -= speed;
        }
        if (GDV5.KeysPressed[KeyEvent.VK_RIGHT] || GDV5.KeysPressed[KeyEvent.VK_D]) {
            x += speed;
        }

        if (x < 0) {
            x = 0;
        }
        if (x + width > GDV5.getMaxWindowX()) {
            x = GDV5.getMaxWindowX() - width;
        }
    }

    public void draw(Graphics2D win) {
        win.setColor(Color.WHITE);
        win.fill(this);
    }
}