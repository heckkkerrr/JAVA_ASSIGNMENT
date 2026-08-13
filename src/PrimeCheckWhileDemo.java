public class PrimeCheckWhileDemo {
    public static void main(String[] args) {
        int number = 29;
        int i = 2;
        boolean isPrime = true;
        while (i <= number / 2) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
            i++;
        }
        if (isPrime && number > 1) {
            System.out.println(number + " is prime.");
        } else {
            System.out.println(number + " is not prime.");
        }
    }
}
