import java.util.Scanner;
//left rotation
public class array_rotation{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        k = k % n;

        for (int i = k; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        for (int i = 0; i < k; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
//right rotation
// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         int[] a = new int[n];

//         for (int i = 0; i < n; i++) {
//             a[i] = sc.nextInt();
//         }

//         int k = sc.nextInt();

//         k = k % n;

//         for (int i = n - k; i < n; i++) {
//             System.out.print(a[i] + " ");
//         }

//         for (int i = 0; i < n - k; i++) {
//             System.out.print(a[i] + " ");
//         }
//     }
// }