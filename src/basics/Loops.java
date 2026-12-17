package basics;

public class Loops {
    public static void main(String[] args) {
        // While loop: print the numbers 1 through 10.
        int i = 1;
        while (i <= 10) {
            System.out.println(i);
            i++;
        }

        // Do-while loop: the body runs at least once.
        int j = 1;
        do {
            System.out.println(j);
            j++;
        } while (j <= 10);

        // For loop: print the numbers 1 through 10.
        for (int k = 1; k <= 10; k++) {
            System.out.println(k);
        }

        // Nested loops: print a right-angled triangle of asterisks.
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Continue skips 5; break exits the loop after printing 8.
        for (int m = 1; m <= 10; m++) {
            if (m == 5) {
                continue;
            }
            if (m > 8) {
                break;
            }
            System.out.println(m);
        }

        // A labeled break exits the outer loop from inside the inner loop.
        search:
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (row == 2 && col == 2) {
                    System.out.println("Found the target at row " + row + ", column " + col);
                    break search;
                }
            }
        }

        // A code block creates a scope for its local variable.
        {
            int blockValue = 10;
            System.out.println("Value inside the block: " + blockValue);
        }
    }
}