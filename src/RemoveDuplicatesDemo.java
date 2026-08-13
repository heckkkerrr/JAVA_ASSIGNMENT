import java.util.Arrays;
public class RemoveDuplicatesDemo {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 3, 5};
        int[] unique = new int[arr.length];
        int count = 0;
        for (int value : arr) {
            boolean duplicate = false;
            for (int i = 0; i < count; i++) {
                if (unique[i] == value) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                unique[count++] = value;
            }
        }
        System.out.println("Unique array: " + Arrays.toString(Arrays.copyOf(unique, count)));
    }
}
