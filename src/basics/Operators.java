package basics;

public class Operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        int x = 5;
        System.out.println("x++ = " + x++);
        System.out.println("Now x = " + x);

        System.out.println("a > b: " + (a > b));
        System.out.println("a == b: " + (a == b));

        int n = 5;
        System.out.println("n & 3 = " + (n & 3));
        System.out.println("n << 1 = " + (n << 1));

        boolean result = (a > b) && (b > 0);
        System.out.println("Logical result: " + result);
    }
}
