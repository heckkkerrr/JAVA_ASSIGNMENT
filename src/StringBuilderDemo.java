public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder("Java");
        builder.append(" Programming");
        builder.insert(4, " is");
        System.out.println("Modified string: " + builder);
        System.out.println("Reverse: " + builder.reverse());
    }
}
