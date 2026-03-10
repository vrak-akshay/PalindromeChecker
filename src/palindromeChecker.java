public class palindromeChecker {

    public static void main(String[] args) {

        String str = "A man a plan a canal Panama";

        String normalized = str.replaceAll("\\s+", "").toLowerCase();

        char[] chars = normalized.toCharArray();

        int start = 0;
        int end = chars.length - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        if (isPalindrome) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
    }
}