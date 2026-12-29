package shapeeditor;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

/**
 * A panel that draws a rectangle (outline or filled).
 */
public class RectanglePanel extends JPanel {

    protected int x = 10;
    protected int y = 10;
    protected int width = 100;
    protected int height = 125;
    protected boolean fill = false;
    protected Color color = Color.RED;

    public void setRectangle(int x, int y, int width, int height, boolean fill, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.fill = fill;
        this.color = color;
        repaint();
    }

    public void setWidth(int width) {
        this.width = width;
        repaint();
    }

    public void setHeight(int height) {
        this.height = height;
        repaint();
    }

    public void setFill(boolean fill) {
        this.fill = fill;
        repaint();
    }

    public boolean getFill() {
        return fill;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        if (fill) {
            g.fillRect(x, y, width, height);
        } else {
            g.drawRect(x, y, width, height);
        }
    }
}
