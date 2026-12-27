import java.util.Scanner;

public class findMinLength {

    static void findMinimumLength(int arr[], int target) {

        int start = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int end = 0; end < arr.length; end++) {

            sum += arr[end];

            while (sum >= target) {

                int length = end - start + 1;

                if (length < minLength) {
                    minLength = length;
                }

                sum -= arr[start];
                start++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println("Minimum length: 0");
        } else {
            System.out.println("Minimum length: " + minLength);
        }
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter array size: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Invalid array size");
                return;
            }

            int arr[] = new int[n];

            System.out.println("Enter positive array elements:");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();

                if (arr[i] <= 0) {
                    System.out.println("Only positive elements are allowed");
                    return;
                }
            }

            System.out.print("Enter target: ");
            int target = sc.nextInt();

            findMinimumLength(arr, target);
        }
    }
}