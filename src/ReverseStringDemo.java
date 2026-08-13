public class ReverseStringDemo {
    public static void main(String[] args) {
        String str = "Java";
        char[] chars = str.toCharArray();
        int start = 0, end = chars.length - 1;
        while (start < end) {
            char temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;
            start++;
            end--;
        }
        System.out.println("Reversed string: " + new String(chars));
    }
}
