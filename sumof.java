public class sumof {
    public static void main(String[] args) {
        int num = 345;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum += digit;
            num = num / 10;
        }

        System.out.println("Sum of digits = " + sum);
    }
}