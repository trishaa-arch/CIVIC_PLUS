import java.util.*;

public class PalindromeChecker {

    static boolean isStringPalindrome(String str) {
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0, right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    static boolean isNumberPalindrome(int num) {
        int original = num, reversed = 0;
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Palindrome Checker =====");
            System.out.println("1. Check String Palindrome");
            System.out.println("2. Check Number Palindrome");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter choice: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter a string: ");
                    String str = sc.nextLine();
                    System.out.println(str + " is " + (isStringPalindrome(str) ? "a palindrome." : "not a palindrome."));
                }
                case 2 -> {
                    System.out.print("Enter a number: ");
                    int num = Integer.parseInt(sc.nextLine().trim());
                    System.out.println(num + " is " + (isNumberPalindrome(num) ? "a palindrome." : "not a palindrome."));
                }
                case 3 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 3);

        sc.close();
    }
}
