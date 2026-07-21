public class matrix {
    public static void main(String[] args) {

        int[][][] arr = {
                {
                        { 1, 2, 3 },
                        { 4, 5, 6 }
                },
                {
                        { 7, 8, 9 },
                        { 10, 11, 12 }
                }
        };

        int sum = 0;

        System.out.println("Elements of 3D array:");

        // Traversing 3D array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    System.out.print(arr[i][j][k] + " ");
                    sum += arr[i][j][k];
                }
                System.out.println();
            }
            System.out.println();
        }

        System.out.println("Sum of all elements = " + sum);
    }
}