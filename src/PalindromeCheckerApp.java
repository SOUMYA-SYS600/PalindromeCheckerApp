public class PalindromeCheckerApp {

    /**
     * Application entry point for UC3.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // Hardcoded input string
        String input = "level";

        // Variable to store reversed string
        String reversed = "";

        // Reverse the string
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }

        // Display strings
        System.out.println("=================================");
        System.out.println("Original String : " + input);
        System.out.println("Reversed String : " + reversed);

        // Compare original and reversed
        if (input.equals(reversed)) {
            System.out.println("Result : It is a PALINDROME");
        } else {
            System.out.println("Result : Not a palindrome");
        }

        System.out.println("=================================");
    }
}