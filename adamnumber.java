
import java.util.Scanner;

class adamnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int square = n * n;

        int reverse = 0;
        int temp = n;

        while (temp > 0) {
            reverse = reverse * 10 + temp % 10;
            temp = temp / 10;
        }

        int reverseSquare = reverse * reverse;

        int rev = 0;
        temp = square;

        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp = temp / 10;
        }

        if (rev == reverseSquare) {
            System.out.println("Adam Number");
        } else {
            System.out.println("Not Adam Number");
        }
    }
}
