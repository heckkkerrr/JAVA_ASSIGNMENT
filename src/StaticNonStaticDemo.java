class MathUtility {
    static int cube(int n) { return n * n * n; }
    int square(int n) { return n * n; }
}
public class StaticNonStaticDemo {
    public static void main(String[] args) {
        System.out.println("Cube: " + MathUtility.cube(3));
        MathUtility utility = new MathUtility();
        System.out.println("Square: " + utility.square(4));
    }
}
