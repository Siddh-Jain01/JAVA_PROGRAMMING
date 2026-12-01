import java.util.Scanner;

public class SecondSmallestElement {

    static int secondSmallest(int arr[], int n) {

        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            if (arr[i] < smallest) {
                second = smallest;
                smallest = arr[i];
            }
            else if (arr[i] < second && arr[i] != smallest) {
                second = arr[i];
            }
        }

        return second;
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

            if (n < 2) {
                System.out.println("At least two elements required");
            } else {
                int result = secondSmallest(arr, n);

                if (result == Integer.MAX_VALUE) {
                    System.out.println("Second smallest element not found");
                } else {
                    System.out.println("Second Smallest = " + result);
                }
            }
        }
    }
}