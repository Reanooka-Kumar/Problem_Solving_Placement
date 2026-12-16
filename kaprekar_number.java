
import java.util.Scanner;

class kaprekar_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int square = n * n;
        int temp = n;
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int divisor = 1;

        for (int i = 1; i <= count; i++) {
            divisor = divisor * 10;
        }

        int right = square % divisor;
        int left = square / divisor;

        if (left + right == n) {
            System.out.println("Kaprekar Number");
        } else {
            System.out.println("Not Kaprekar Number");
        }
    }
}
