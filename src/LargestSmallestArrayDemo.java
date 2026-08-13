public class LargestSmallestArrayDemo {
    public static void main(String[] args) {
        int[] numbers = {12, 5, 18, 7, 3, 9};
        int largest = numbers[0];
        int smallest = numbers[0];
        for (int value : numbers) {
            if (value > largest) largest = value;
            if (value < smallest) smallest = value;
        }
        System.out.println("Largest: " + largest);
        System.out.println("Smallest: " + smallest);
    }
}
