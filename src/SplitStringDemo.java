public class SplitStringDemo {
    public static void main(String[] args) {
        String sentence = "Java is a programming language";
        String[] words = sentence.split(" ");
        for (String word : words) {
            System.out.println(word);
        }
    }
}
