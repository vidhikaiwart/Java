package basics;

public class VariablesAndDataTypes {
    public static void main(String[] args) {
        // Primitive data types
        byte b = 5;
        short s = 10;
        int i = 4000;
        long l = 10000;

        float f = 10.54f;
        double d = 23.0987;

        char c = 'a';
        boolean bool = false;

        System.out.println("Integer values: " + b + ", " + s + ", " + i + ", " + l);
        System.out.println("Float value: " + f);
        System.out.println("Double value: " + d);
        System.out.println("Character value: " + c);
        System.out.println("Boolean value: " + bool);

        // Different number systems
        int bin = 0b101;
        int oct = 05;
        int hex = 0x5;
        int hex15 = 0xf;

        System.out.println("Binary 0b101: " + bin);
        System.out.println("Octal 05: " + oct);
        System.out.println("Hexadecimal 0x5: " + hex);
        System.out.println("Hexadecimal 0xf: " + hex15);

        // Underscores improve readability
        int largeNum = 12_34_56_789;
        System.out.println("Large number: " + largeNum);

        // Declaration and definition
        int x;
        x = 4;
        System.out.println("x: " + x);

        // Check data types using wrapper classes
        printType("byte", b);
        printType("short", s);
        printType("int", i);
        printType("long", l);
        printType("float", f);
        printType("double", d);
        printType("char", c);
        printType("boolean", bool);

        // Wrapper classes also provide useful constants and parsing methods
        System.out.println("Integer range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        int parsedInt = Integer.parseInt("123");
        System.out.println("Parsed int: " + parsedInt);
    }

    private static void printType(String name, Object value) {
        System.out.println(name + " type: " + value.getClass().getSimpleName());
    }
}