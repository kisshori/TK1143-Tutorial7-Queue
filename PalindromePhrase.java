import java.util.*;

public class PalindromePhrase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Palindrome Phrase Checker ===");
        System.out.println("Spaces, punctuation and capital letters are ignored.");
        System.out.print("Enter number of test cases (max 100): ");
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 1; i <= t; i++) {
            System.out.print("Enter phrase " + i + " (max 50 characters): ");
            String line = sc.nextLine();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (char c : line.toCharArray()) {
                if (Character.isLetterOrDigit(c)) {
                    char lower = Character.toLowerCase(c);
                    stack.push(lower);
                    queue.add(lower);
                }
            }

            boolean isPalindrome = true;
            while (!stack.isEmpty()) {
                if (stack.pop() != queue.remove()) {
                    isPalindrome = false;
                    break;
                }
            }

            System.out.println("Result: " + (isPalindrome ? "Yes" : "No"));
            System.out.println();
        }
    }
}