abstract class ShapeAbstract { abstract void draw(); }
class CircleAbstract extends ShapeAbstract { @Override void draw() { System.out.println("Drawing a circle"); } }
public class AbstractClassDemo {
    public static void main(String[] args) {
        ShapeAbstract shape = new CircleAbstract();
        shape.draw();
    }
}
