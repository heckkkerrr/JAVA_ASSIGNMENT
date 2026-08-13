public class BitwiseOperationsDemo {
    public static void main(String[] args) {
        int a = 5; // 0101
        int b = 3; // 0011
        System.out.println("AND: " + (a & b));
        System.out.println("OR: " + (a | b));
        System.out.println("XOR: " + (a ^ b));
        System.out.println("Left shift: " + (a << 1));
        System.out.println("Right shift: " + (a >> 1));
    }
}
