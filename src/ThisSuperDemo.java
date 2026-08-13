class Parent {
    String name = "Parent";
    Parent() { System.out.println("Parent constructor called"); }
    void display() { System.out.println("Name: " + name); }
}
class Child extends Parent {
    int age;
    Child(int age) { this.age = age; System.out.println("Child constructor called"); }
    void displayChild() { super.display(); System.out.println("Age: " + this.age); }
}
public class ThisSuperDemo {
    public static void main(String[] args) {
        Child child = new Child(21);
        child.displayChild();
    }
}
