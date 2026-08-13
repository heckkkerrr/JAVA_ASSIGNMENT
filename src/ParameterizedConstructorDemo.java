class Employee {
    String name; int id;
    Employee(String name, int id) { this.name = name; this.id = id; }
    void display() { System.out.println("Employee: " + name + ", ID: " + id); }
}
public class ParameterizedConstructorDemo {
    public static void main(String[] args) {
        Employee employee = new Employee("Ravi", 25);
        employee.display();
    }
}
