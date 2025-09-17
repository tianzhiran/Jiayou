/**
 * A rectangle shape with a length and width, extending the AbstractShape class.
 * 
 * @author Kyle Robert Harrison
 * @version 1.0, 27 Feb 2025
 */
public class Rectangle extends AbstractShape {
    private double length;
    private double width;

    /**
     * Creates a new rectangle with the given length and width.
     * @param length The length of the rectangle.
     * @param width The width of the rectangle.
     */
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public double perimeter() {
        return 2 * (length + width);
    }

    @Override
    public String getName() {
        return "Rectangle";
    }
}
