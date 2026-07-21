public class PalindromeCheck {
    public static void main(String[] args) {

        String str = "madam";
        char[] S = str.toCharArray();

        int start = 0;
        int end = S.length - 1;

        boolean isPalindrome = true;

        while (start < end) {
            if (S[start] != S[end]) {
                isPalindrome = false;
                break;
            }

            start++;
            end--;
        }

        if (isPalindrome) {
            System.out.println(str + " is a palindrome");
        } else {
            System.out.println(str + " is not a palindrome");
        }
    }
}