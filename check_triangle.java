
// 6. Check whether three sides can form a triangle.
// Condition: a + b > c, a + c > b, b + c > a.

import java.util.Scanner;

class check_triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > 0 && b > 0 && c > 0 &&
            a + b > c && a + c > b && b + c > a) {
            System.out.println("Triangle is possible");
        } else {
            System.out.println("Triangle is not possible");
        }
    }
}
