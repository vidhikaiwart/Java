package basics;

public class ConditionalStatements {
    public static void main(String[] args) {
        // Basic if-else: choose one of two branches.
        int number = 7;
        if (number % 2 == 0) {
            System.out.println("number is even");
        } else {
            System.out.println("number is odd");
        }

        // if-else-if ladder: test multiple conditions in order.
        int value = 2;
        if (value == 1) {
            System.out.println("value is 1");
        } else if (value == 2) {
            System.out.println("value is 2");
        } else if (value == 3) {
            System.out.println("value is 3");
        } else {
            System.out.println("value is not 1, 2, or 3");
        }

        // switch: break prevents execution from continuing into the next case.
        int i = 3;
        switch (i) {
            case 1:
                System.out.println("i is 1");
                break;
            case 2:
                System.out.println("i is 2");
                break;
            case 3:
                System.out.println("i is 3");
                break;
            default:
                System.out.println("i is greater than 3");
                break;
        }

        // A switch can be nested when a second value needs its own branching.
        int j = 5;
        int k = 1;
        switch (j) {
            case 4:
                System.out.println("j is 4");
                break;
            case 5:
                System.out.println("j is 5");
                switch (k) {
                    case 1:
                        System.out.println("k is 1");
                        break;
                    case 2:
                        System.out.println("k is 2");
                        break;
                    default:
                        System.out.println("k is neither 1 nor 2");
                        break;
                }
                break;
            default:
                System.out.println("j is neither 4 nor 5");
                break;
        }
    }
}