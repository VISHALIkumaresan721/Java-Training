public class SelectiveSearch {
    public static void main(String[] args) {

        String str = "programming"; // you can change this
        char target = 'g';          // character to search

        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target) {
                count++;
            }
        }

        System.out.println("Character: " + target);
        System.out.println("Occurrences: " + count);
    }
}