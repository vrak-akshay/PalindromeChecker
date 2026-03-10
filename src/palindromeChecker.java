public class palindromeChecker {

    private String text;

    public palindromeChecker(String text) {
        this.text = text;
    }

    public boolean checkPalindrome() {
        char[] chars = text.toCharArray();
        int start = 0;
        int end = chars.length - 1;

        while (start < end) {
            if (chars[start] != chars[end]) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        palindromeChecker checker = new palindromeChecker("madam");

        if (checker.checkPalindrome()) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
    }
}