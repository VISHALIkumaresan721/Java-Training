public class PositiveNegativeZero {
    public static void main(String[] args) {
        int[] arr = {10, -15, 20, 25, 30, 33,0};

        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 1) {
                positiveCount++;
            } else if (arr[i] == 0) {
                zeroCount++;
            } else if (arr[i] < 0) {
                negativeCount++;
            }
        }

        System.out.println("positive numbers count: " + positiveCount);
        System.out.println("negative numbers count: " + negativeCount);
        System.out.println("zero numbers count: " + zeroCount);
    }
}