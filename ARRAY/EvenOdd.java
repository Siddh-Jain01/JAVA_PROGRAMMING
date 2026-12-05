import java.util.Scanner;

public class EvenOdd {

    static void countEvenOdd(int arr[], int n) {

        int even = 0;
        int odd = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even Numbers = " + even);
        System.out.println("Odd Numbers = " + odd);
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter array size:");
            int n = sc.nextInt();

            int arr[] = new int[n];

            System.out.println("Enter array elements:");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            countEvenOdd(arr, n);
        }
    }
}