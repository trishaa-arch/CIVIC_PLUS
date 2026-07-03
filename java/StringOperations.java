import java.util.*;

public class StringOperations {

    static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) count++;
        }
        return count;
    }

    static int countConsonants(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if (Character.isLetter(c) && "aeiou".indexOf(c) == -1) count++;
        }
        return count;
    }

    static int countWords(String s) {
        String trimmed = s.trim();
        if (trimmed.isEmpty()) return 0;
        return trimmed.split("\\s+").length;
    }

    static boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return cleaned.equals(reverse(cleaned));
    }

    static String toUpper(String s) {
        return s.toUpperCase();
    }

    static String toLower(String s) {
        return s.toLowerCase();
    }

    static Map<Character, Integer> charFrequency(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            if (c == ' ') continue;
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        return freq;
    }

    static boolean isAnagram(String s1, String s2) {
        char[] a1 = s1.replaceAll("\\s", "").toLowerCase().toCharArray();
        char[] a2 = s2.replaceAll("\\s", "").toLowerCase().toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        return Arrays.equals(a1, a2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.println("\nOriginal: " + input);
        System.out.println("Reversed: " + reverse(input));
        System.out.println("Vowel Count: " + countVowels(input));
        System.out.println("Consonant Count: " + countConsonants(input));
        System.out.println("Word Count: " + countWords(input));
        System.out.println("Is Palindrome: " + isPalindrome(input));
        System.out.println("Uppercase: " + toUpper(input));
        System.out.println("Lowercase: " + toLower(input));
        System.out.println("Character Frequency: " + charFrequency(input));

        System.out.print("\nEnter another string to check anagram: ");
        String second = sc.nextLine();
        System.out.println("Are Anagrams: " + isAnagram(input, second));

        sc.close();
    }
}
