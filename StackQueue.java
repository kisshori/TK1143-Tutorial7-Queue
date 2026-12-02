import java.util.*;

public class StackQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Stack & Queue ===");
        System.out.println("Letters are pushed onto the stack.");
        System.out.println("'*' pops from the stack and adds to the queue.");
        System.out.print("Enter number of test cases (1-100): ");
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 1; i <= t; i++) {
            System.out.print("Enter string for test case " + i + " (max 80 characters): ");
            String line = sc.nextLine().trim();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (char c : line.toCharArray()) {
                if (Character.isLetter(c)) {
                    stack.push(c);
                } else if (c == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            // print stack (top to bottom)
            StringBuilder sb = new StringBuilder("[ ");
            for (int j = stack.size() - 1; j >= 0; j--) {
                sb.append(stack.get(j)).append(" ");
            }
            sb.append("] [ ");

            // print queue (front to rear)
            for (char c : queue) {
                sb.append(c).append(" ");
            }
            sb.append("]");

            System.out.println("Output (stack, queue): " + sb);
            System.out.println();
        }
    }
}