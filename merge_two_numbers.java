
import java.util.Scanner;

class merge_two_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int temp = b;
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int multiplier = 1;

        for (int i = 1; i <= count; i++) {
            multiplier = multiplier * 10;
        }

        int result = a * multiplier + b;

        System.out.println("Merged number = " + result);
    }
}
