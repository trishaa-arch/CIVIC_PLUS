import java.util.*;

public class ArrayOperations {

    static int[] readArray(Scanner sc) {
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        return arr;
    }

    static void printArray(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    static int sum(int[] arr) {
        int total = 0;
        for (int x : arr) total += x;
        return total;
    }

    static int max(int[] arr) {
        int m = arr[0];
        for (int x : arr) if (x > m) m = x;
        return m;
    }

    static int min(int[] arr) {
        int m = arr[0];
        for (int x : arr) if (x < m) m = x;
        return m;
    }

    static double average(int[] arr) {
        return (double) sum(arr) / arr.length;
    }

    static int[] sortAscending(int[] arr) {
        int[] copy = arr.clone();
        Arrays.sort(copy);
        return copy;
    }

    static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = readArray(sc);

        System.out.println("\nOriginal Array: ");
        printArray(arr);

        System.out.println("Sum: " + sum(arr));
        System.out.println("Max: " + max(arr));
        System.out.println("Min: " + min(arr));
        System.out.printf("Average: %.2f%n", average(arr));

        System.out.println("Sorted Ascending: ");
        printArray(sortAscending(arr));

        int[] reversed = arr.clone();
        reverseArray(reversed);
        System.out.println("Reversed Array: ");
        printArray(reversed);

        System.out.print("Enter a number to search: ");
        int key = sc.nextInt();
        int index = linearSearch(arr, key);
        System.out.println(index != -1 ? "Element found at index " + index : "Element not found.");

        sc.close();
    }
}
