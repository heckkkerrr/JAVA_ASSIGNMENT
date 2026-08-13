class Student {
    String name; int rollNumber;
    Student() { this("Unknown", 0); }
    Student(String name, int rollNumber) { this.name = name; this.rollNumber = rollNumber; }
    void display() { System.out.println("Name: " + name + ", Roll Number: " + rollNumber); }
}
public class ConstructorDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Rahul", 10);
        s1.display();
        s2.display();
    }
}
