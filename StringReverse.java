public class StringReverse {
    public static void main(String[] args) {

        String str = "hello";
        char[] S = str.toCharArray();

        int start = 0;
        int end = S.length - 1;

        while (start < end) {
            char temp = S[start];
            S[start] = S[end];
            S[end] = temp;

            start++;
            end--;
        }

        System.out.println(new String(S));
    }
}