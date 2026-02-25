public class PalindromeCheckerApp {

    /**
     * Application entry point for UC2.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // Hardcoded input string
        String input = "madam";

        // Assume it is palindrome initially
        boolean isPalindrome = true;

        // Loop only till half of the string
        for (int i = 0; i < input.length() / 2; i++) {

            // Compare characters from both ends
            if (input.charAt(i) != input.charAt(input.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        // Display Result
        System.out.println("=================================");
        System.out.println("Input String : " + input);

        if (isPalindrome) {
            System.out.println("Result : It is a PALINDROME");
        } else {
            System.out.println("Result : Not a palindrome");
        }

        System.out.println("=================================");
    }
}