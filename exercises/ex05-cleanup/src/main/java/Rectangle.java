/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {

    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle.
     *
     * @param factor the factor by which to scale the rectangle
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
