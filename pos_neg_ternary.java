
// 2. Check whether a number is positive, negative or zero using ternary operator.

import java.util.Scanner;

class pos_neg_ternary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String result = (n > 0) ? "Positive" :
                        (n < 0) ? "Negative" : "Zero";

        System.out.println(result);
    }
}
