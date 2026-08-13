class Box {
    Box() { System.out.println("Default constructor called"); }
    Box(int length) { System.out.println("Single-parameter constructor called with value " + length); }
    Box(int length, int breadth) { System.out.println("Two-parameter constructor called with values " + length + " and " + breadth); }
}
public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        new Box();
        new Box(10);
        new Box(10, 20);
    }
}
