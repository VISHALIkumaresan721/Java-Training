public class RemoveWhiteSpace {
    public static void main(String[] args) {

        String str = "Hello World Java"; // input string
        String result = "";              // to store output

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // check if character is NOT a space
            if (ch != ' ') {
                result = result + ch; // add character
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("After Removing Spaces: " + result);
    }
}
