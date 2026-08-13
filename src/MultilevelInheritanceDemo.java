class GrandParent { void show() { System.out.println("GrandParent class"); } }
class ParentLevel extends GrandParent { void display() { System.out.println("Parent class"); } }
class ChildLevel extends ParentLevel { void print() { System.out.println("Child class"); } }
public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        ChildLevel child = new ChildLevel();
        child.show();
        child.display();
        child.print();
    }
}
