interface Shape { double area(); }
class Circle implements Shape {
    private final double radius;
    Circle(double radius) { this.radius = radius; }
    @Override public double area() { return Math.PI * radius * radius; }
}
class Rectangle implements Shape {
    private final double length; private final double breadth;
    Rectangle(double length, double breadth) { this.length = length; this.breadth = breadth; }
    @Override public double area() { return length * breadth; }
}
public class AbstractionDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());
    }
}
