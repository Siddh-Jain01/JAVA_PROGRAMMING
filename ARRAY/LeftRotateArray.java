import java.util.Scanner;

public class LeftRotateArray {
    
    static void leftRotate(int arr[], int n) {

        int first = arr[0];

        for (int i = 0; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[n - 1] = first;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter array size:");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Invalid array size");
                return;
            }

            int arr[] = new int[n];

            System.out.println("Enter array elements:");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            leftRotate(arr, n);

            System.out.println("Array after left rotation:");

            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }

    
}
