
// 6. Check whether a number is odd or even using ternary operator.

import java.util.Scanner;

class odd_even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String result = (n % 2 == 0) ? "Even" : "Odd";

        System.out.println(result);
    }
}
