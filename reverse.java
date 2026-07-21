import java.util.Arrays;

public class reverse {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int[] rev = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }

        System.out.println("Reverse Array:");
        System.out.println(Arrays.toString(rev));
    }
}