
import java.util.Scanner;

class print_digits_with_space {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String n = sc.next();

        for (int i = 0; i < n.length(); i++) {
            System.out.print(n.charAt(i) + " ");
        }
    }
}
