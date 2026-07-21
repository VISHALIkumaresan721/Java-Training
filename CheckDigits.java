public class CheckDigits {
    public static void main(String[] args) {

        String str = "12345"; // change input

        boolean isDigit = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // ASCII range for digits: 48–57
            if (ch < '0' || ch > '9') {
                isDigit = false;
                break;
            }
        }

        if (isDigit) {
            System.out.println("String contains only digits");
        } else {
            System.out.println("String contains non-digit characters");
        }
    }
}