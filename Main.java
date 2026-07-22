public class Main{
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9};
        int k = 3;

        int result = maxSumSubarray(arr, k);
        System.out.println("Maximum sum: " + result);
    }

    public static int maxSumSubarray(int[] arr, int k) {
        int i = 0, j = 0;
        int sum = 0;
        int maxSum = 0;


        for (; j < k; j++) {
            sum += arr[j];
        }
        maxSum = sum;


        while (j < arr.length) {
            sum -= arr[i];
            i++;
            sum += arr[j];
            j++;

            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }
}
