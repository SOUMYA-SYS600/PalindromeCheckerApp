/**
 * ================================================================
 * MAIN CLASS - UseCase12PalindromeCheckerApp
 * ================================================================
 *
 * Use Case 12: Strategy Pattern for Palindrome Algorithms
 *
 * Description:
 * Demonstrates how different palindrome algorithms can be
 * selected dynamically using the Strategy Design Pattern.
 *
 * @author Developer
 * @version 12.0
 */

public class PalindromeCheckerApp {

    /**
     * Application entry point for UC12.
     */
    public static void main(String[] args) {

        // Input string
        String input = "level";

        // Inject strategy
        PalindromeStrategy strategy = new StackStrategy();

        // Execute selected algorithm
        boolean result = strategy.check(input);

        // Display result
        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + result);
    }
}


/**
 * ================================================================
 * INTERFACE - PalindromeStrategy
 * ================================================================
 *
 * Defines a contract for palindrome checking algorithms.
 */
interface PalindromeStrategy {

    boolean check(String input);
}


/**
 * ================================================================
 * CLASS - StackStrategy
 * ================================================================
 *
 * Stack-based implementation of PalindromeStrategy.
 */
class StackStrategy implements PalindromeStrategy {

    /**
     * Implements palindrome validation using Stack.
     */
    public boolean check(String input) {

        // Create stack
        java.util.Stack<Character> stack = new java.util.Stack<>();

        // Push characters to stack
        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        // Compare characters
        for (char c : input.toCharArray()) {

            if (c != stack.pop()) {
                return false;
            }
        }

        return true;
    }
}