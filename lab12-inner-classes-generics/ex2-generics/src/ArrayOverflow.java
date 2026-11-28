// Checked exception (extends Exception, not RuntimeException)
public class ArrayOverflow extends Exception {
    public ArrayOverflow() {
        super("The array is full, the element cannot be inserted");
    }
}
