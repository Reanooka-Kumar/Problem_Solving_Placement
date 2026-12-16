
// 3. Check whether a character is an alphabet or not using ternary operator.

import java.util.Scanner;

class alphabet_not {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);

        String result = ((ch >= 'A' && ch <= 'Z') ||
                         (ch >= 'a' && ch <= 'z'))
                         ? "Alphabet" : "Not Alphabet";

        System.out.println(result);
    }
}
