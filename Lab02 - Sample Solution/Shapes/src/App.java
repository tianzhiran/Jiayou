/**
 * Demonstration of using interfaces, abstract classes, and generics in Java.
 * 
 * @author Kyle Robert Harrison
 * @version 1.0, 27 Feb 2025
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Part 1 - Interfaces
        Shape shape = new Circle(5);
        System.out.println("Circle Area: " + shape.area());
        System.out.println("Circle Perimeter: " + shape.perimeter());

        shape = new Rectangle(4, 6);
        System.out.println("Rectangle Area: " + shape.area());
        System.out.println("Rectangle Perimeter: " + shape.perimeter());

        // Part 2 - Abstract Classes
        AbstractShape abstractShape = new Circle(5);
        System.out.println(abstractShape.getName());
        abstractShape.display();

        abstractShape = new Rectangle(4, 6);
        System.out.println(abstractShape.getName());
        abstractShape.display();

        //Part 3 - Generics
        Box<AbstractShape> shapeBox = new Box<>();

        shapeBox.setItem(new Circle(1));
        AbstractShape boxShape = shapeBox.getItem();
        System.out.println(boxShape.getName());
        boxShape.display();

        shapeBox.setItem(new Rectangle(2, 3));
        boxShape = shapeBox.getItem();
        System.out.println(boxShape.getName());
        boxShape.display();
    }
}
