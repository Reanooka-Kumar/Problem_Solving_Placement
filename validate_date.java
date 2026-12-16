
// 7. Validate a date in dd/mm/yyyy format.

import java.util.Scanner;

class validate_date {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int maxDays = 0;

        if (month >= 1 && month <= 12 && year > 0) {

            switch (month) {
                case 1: case 3: case 5: case 7:
                case 8: case 10: case 12:
                    maxDays = 31;
                    break;

                case 4: case 6: case 9: case 11:
                    maxDays = 30;
                    break;

                case 2:
                    if (year % 400 == 0 ||
                        (year % 4 == 0 && year % 100 != 0)) {
                        maxDays = 29;
                    } else {
                        maxDays = 28;
                    }
                    break;
            }

            if (day >= 1 && day <= maxDays) {
                System.out.println("Valid Date");
            } else {
                System.out.println("Invalid Date");
            }

        } else {
            System.out.println("Invalid Date");
        }
    }
}
