class StudentCopy {
    String name; int id;
    StudentCopy(String name, int id) { this.name = name; this.id = id; }
    StudentCopy(StudentCopy other) { this.name = other.name; this.id = other.id; }
    void display() { System.out.println("Name: " + name + ", ID: " + id); }
}
public class CopyConstructorDemo {
    public static void main(String[] args) {
        StudentCopy s1 = new StudentCopy("Nina", 101);
        StudentCopy s2 = new StudentCopy(s1);
        s2.display();
    }
}
