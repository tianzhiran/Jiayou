/**
 * A simple generic class that can hold a single item of any type.
 * 
 * @author Kyle Robert Harrison
 * @version 1.0, 27 Feb 2025
 */
public class Box<T> {
    private T item;

    /**
     * Sets the item in the box.
     * @param item The item to store in the box.
     */
    public void setItem(T item) {
        this.item = item;
    }

    /**
     * Gets the item in the box.
     * @return The item in the box.
     */
    public T getItem() {
        return item;
    }
}