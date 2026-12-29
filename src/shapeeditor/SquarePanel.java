package shapeeditor;

import java.awt.Color;

/**
 * A rectangle whose sides are always equal.
 */
public class SquarePanel extends RectanglePanel {

    public SquarePanel() {
        this.x = 25;
        this.y = 25;
        this.width = 75;
        this.height = 75;
        this.color = Color.BLUE;
    }

    public void setSquare(int x, int y, int size, boolean fill, Color color) {
        setRectangle(x, y, size, size, fill, color);
    }

    /** Sets the size of the square (width and height stay equal). */
    @Override
    public void setWidth(int size) {
        this.width = size;
        this.height = size;
        repaint();
    }

    /** Sets the size of the square (width and height stay equal). */
    @Override
    public void setHeight(int size) {
        setWidth(size);
    }
}
