public class minmax {
    public static void main(String[] args) {
        int[] arr = { 10, 5, 25, 3, 15, 8 };

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Minimum value = " + min);
        System.out.println("Maximum value = " + max);
    }
}