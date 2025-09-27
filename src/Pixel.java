import java.awt.*;

public class Pixel {
    private final char value = '█';
    private Color color;

    public Pixel(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public char getValue() {
        return value;
    }
}
