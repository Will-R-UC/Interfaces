import java.awt.*;
import java.util.ArrayList;

public class BigRectLister {
    public static void main(String[] args) {

        BigRectangleFilter rectFilter = new BigRectangleFilter();
        ArrayList<Rectangle> rects = new ArrayList<>();

        rects.add(new Rectangle(1, 2));
        rects.add(new Rectangle(2, 2));
        rects.add(new Rectangle(1, 3));
        rects.add(new Rectangle(2, 2));

        rects.add(new Rectangle(4, 3));
        rects.add(new Rectangle(7, 2));
        rects.add(new Rectangle(8, 10));
        rects.add(new Rectangle(3, 5));
        rects.add(new Rectangle(20, 5));
        rects.add(new Rectangle(13, 11));

        System.out.println("\n> Rectangles (W, H):");

        for (Rectangle rect : rects) {
            System.out.println("R (" + (int) rect.getWidth() + ", " + (int) rect.getHeight() + ")");
        }

        System.out.println("\n> Rectangles with a perimeter over 10 (W, H):");

        for (Rectangle rect : rects) {
            if (rectFilter.accept(rect)) {
                System.out.println(("R (" + (int) rect.getWidth() + ", " + (int) rect.getHeight() + ")"));
            }
        }
    }
}
