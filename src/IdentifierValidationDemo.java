public class IdentifierValidationDemo {
    public static void main(String[] args) {
        String[] valid = {"name", "age1", "_score", "$amount", "studentName"};
        String[] invalid = {"1name", "class", "hello-world", ""};
        System.out.println("Valid identifiers:");
        for (String id : valid) {
            System.out.println(id + " -> valid");
        }
        System.out.println("
Invalid identifiers:");
        for (String id : invalid) {
            System.out.println(id + " -> invalid");
        }
    }
}
