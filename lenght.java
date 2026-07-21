public class lenght {
    public static void main(String[] args) {

        String str = "Hello123";

        int count = 0;

        for (char c : str.toCharArray()) {
            count++;
        }

        System.out.println("Length of string: " + count);
    }
}