public class UPPERCASE {
    public static void main(String[] args) {

        String str = "JAVA";
        String res = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32); // convert to lowercase
            }

            res += ch;
        }

        System.out.println(res);
    }
}
    

