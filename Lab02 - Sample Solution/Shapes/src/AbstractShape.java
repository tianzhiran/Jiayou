/**
 * Abstract class for shapes, defining additional methods for displaying the area and perimeter 
 * and retrieving the name of the shape.
 * 
 * @author Kyle Robert Harrison
 * @version 1.0, 27 Feb 2025
 */
public abstract class AbstractShape implements Shape{

    /**
     * Calculates and displays the area and perimeter of the shape.
     */
    public void display() {
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }

    /**
     * Gets the name of the shape.
     * @return The name of the shape.
     */
    public abstract String getName();
}
