package basics;

public class Methods {
    // A method with no input and no return value.
    public static void greet() {
        System.out.println("Hello");
    }

    // A method that accepts a name but does not return a value.
    public static void sayHello(String name) {
        System.out.println("Hello " + name);
    }

    // A method with a return value.
    public static int getNumber() {
        return 10;
    }

    // Overloaded methods share a name but accept different parameter lists.
    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    // Calling fun1 starts a chain of method calls: fun1 -> fun2 -> fun3.
    public static void fun1() {
        fun2();
        System.out.println("Hi");
    }

    public static void fun2() {
        fun3();
        System.out.println("Hello");
    }

    public static void fun3() {
        System.out.println("How are you?");
    }

    // Recursion counts down to the base case, then prints while returning.
    public static void printNumbers(int n) {
        if (n == 0) {
            return;
        }

        printNumbers(n - 1);
        System.out.println(n);
    }

    public static void main(String[] args) {
        greet();
        sayHello("Vidhi");
        System.out.println(getNumber());
        System.out.println(sum(2, 4));
        System.out.println(sum(2, 4, 6));
        fun1();
        printNumbers(5);
    }
}