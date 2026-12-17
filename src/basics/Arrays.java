package basics;

public class Arrays {
    public static void main(String[] args) {
        // Create an integer array with space for three roll numbers.
        int[] rollNumbers = new int[3];
        // Array indexes start at 0, so the valid indexes here are 0, 1, and 2.
        rollNumbers[0] = 1001;
        rollNumbers[1] = 102;
        rollNumbers[2] = 103;

        System.out.println("Roll numbers:");
        // Use the array's length to visit each element in order.
        for (int i = 0; i < rollNumbers.length; i++) {
            System.out.println(rollNumbers[i]);
        }

        // A two-dimensional array stores rows of integer marks.
        int[][] marks = {
            {12, 14, 56},
            {24, 45, 67},
            {45, 67, 78}
        };

        System.out.println("Marks:");
        // The outer loop selects a row; the inner loop visits its values.
        for (int i = 0; i < marks.length; i++) {
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print(marks[i][j] + " ");
            }
            System.out.println();
        }
    }
}