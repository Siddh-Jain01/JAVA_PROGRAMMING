 import java.util.Scanner;

public class findSubarray {

    static void findSubarraySum(int arr[], int target) {

        int sum = 0;
        int start = 0;

        for (int end = 0; end < arr.length; end++) {

            sum = sum + arr[end];

            while (sum > target && start <= end) {
                sum = sum - arr[start];
                start++;
            }

            if (sum == target) {
                System.out.println("Subarray found");
                System.out.println("Start index: " + start);
                System.out.println("End index: " + end);
                return;
            }
        }

        System.out.println("No subarray found");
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
            }

            System.out.print("Enter target sum: ");
            int target = sc.nextInt();

            findSubarraySum(arr, target);
        }
    }
}
