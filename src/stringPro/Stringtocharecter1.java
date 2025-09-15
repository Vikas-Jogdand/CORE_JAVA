package stringPro;

public class Stringtocharecter1 {
    public static void main(String[] args) {
        String[] strArr = {"java", "code"};

        for (String s : strArr) {
            char[] ch = s.toCharArray();
            System.out.println("String: " + s);

            for (char c : ch) {
                System.out.print(c + " ");
            }

            System.out.println(); // new line after each string
        }
    }
}
