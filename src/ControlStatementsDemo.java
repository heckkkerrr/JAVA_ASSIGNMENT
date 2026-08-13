public class ControlStatementsDemo {
    public static void main(String[] args) {
        int marks = 75;
        if (marks >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        int day = 3;
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            default -> System.out.println("Other day");
        }

        for (int i = 1; i <= 5; i++) {
            System.out.println("Loop value: " + i);
        }
    }
}
