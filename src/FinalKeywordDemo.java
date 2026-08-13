class FinalExample {
    final int MAX_VALUE = 100;
    final void display() { System.out.println("Maximum value is: " + MAX_VALUE); }
}
final class FinalChild extends FinalExample { }
public class FinalKeywordDemo {
    public static void main(String[] args) {
        final int COUNT = 5;
        System.out.println("COUNT = " + COUNT);
        FinalExample example = new FinalExample();
        example.display();
    }
}
