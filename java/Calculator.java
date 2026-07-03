import java.util.*;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Simple Calculator =====");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Modulus");
            System.out.println("6. Power");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter choice: ");
                sc.next();
            }
            choice = sc.nextInt();

            if (choice == 7) {
                System.out.println("Exiting... Goodbye!");
                break;
            }

            if (choice < 1 || choice > 6) {
                System.out.println("Invalid choice, try again.");
                continue;
            }

            System.out.print("Enter first number: ");
            double a = sc.nextDouble();
            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            switch (choice) {
                case 1 -> System.out.printf("Result: %.2f%n", a + b);
                case 2 -> System.out.printf("Result: %.2f%n", a - b);
                case 3 -> System.out.printf("Result: %.2f%n", a * b);
                case 4 -> {
                    if (b == 0) {
                        System.out.println("Error: Division by zero is not allowed.");
                    } else {
                        System.out.printf("Result: %.2f%n", a / b);
                    }
                }
                case 5 -> {
                    if (b == 0) {
                        System.out.println("Error: Modulus by zero is not allowed.");
                    } else {
                        System.out.printf("Result: %.2f%n", a % b);
                    }
                }
                case 6 -> System.out.printf("Result: %.2f%n", Math.pow(a, b));
            }
        } while (choice != 7);

        sc.close();
    }
}
