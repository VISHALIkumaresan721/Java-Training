public class ProductOfDigits {

    // Private function to calculate product of digits
    private static int calculateProductOfDigits(int[] arr) {
        int product = 1;

        for (int i = 0; i < arr.length; i++) {
            product = product * arr[i];
        }

        return product;
    }

    public static void main(String[] args) {

        // Declare and initialize array
        int[] arr = { 1, 2, 3, 4, 5 };

        // Calling private function
        int result = calculateProductOfDigits(arr);

        System.out.println("Product of array elements = " + result);
    }
}