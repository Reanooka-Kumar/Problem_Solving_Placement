
import java.util.Scanner;

class split_phone_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter phone number: ");
        String number = sc.next();

        System.out.println(
            number.substring(0, 3) + "-" +
            number.substring(3, 6) + "-" +
            number.substring(6, 10)
        );
    }
}
