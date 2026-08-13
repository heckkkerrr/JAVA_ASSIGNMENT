class Calculator {
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
}
class Vehicle { public void move() { System.out.println("Vehicle is moving"); } }
class Car extends Vehicle {
    @Override public void move() { System.out.println("Car is moving"); }
}
public class MethodOverloadingOverridingDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));
        System.out.println(calc.add(2.5, 3.5));
        Vehicle vehicle = new Car();
        vehicle.move();
    }
}
