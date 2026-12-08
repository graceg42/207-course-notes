/** Represents a rectangle with a width and a height. */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Calculates the area of this rectangle.
     *
     * @return the width multiplied by the height
     */
    public double area() {
        return width * height;
    }

    /**
     * Multiplies both dimensions by the given factor.
     *
     * @param factor the multiplier applied to the width and height
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Checks whether this rectangle has a greater area than another rectangle.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle has a greater area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}