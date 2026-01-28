import java.awt.Rectangle;

public class BigRectangleFilter implements Filter<Rectangle> {
    public boolean accept(Rectangle rect) {
        return 10 < 2 * (rect.getWidth() + rect.getHeight());
    }
}