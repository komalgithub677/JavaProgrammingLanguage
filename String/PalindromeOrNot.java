package String;

public class PalindromeOrNot {
    public static boolean isPalindrome(String str) {
        for (int i = 0; i < str.length() / 2; i++) {
            int n = str.length();
            if (str.charAt(i) != str.charAt(n - 1 - i)) {
                // not a palindrome
                return false;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String str = "komal";
        System.out.println(isPalindrome(str));
    }
}
