/**
 * A circle shape with a radius, extending the AbstractShape class.
 * 
 * @author Kyle Robert Harrison
 * @version 1.0, 27 Feb 2025
 */
public class Circle extends AbstractShape{
    /**
     * The radius of the circle.
     */
    private double radius;

    /**
     * Creates a new circle with the given radius.
     * @param radius The radius of the circle.
     */
    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String getName() {
        return "Circle";
    }
}
