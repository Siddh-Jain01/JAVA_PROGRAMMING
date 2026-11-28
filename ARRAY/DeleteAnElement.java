import java.util.Scanner;

public class DeleteAnElement {
    
    static void delete(int arr[], int n, int pos) {

        for (int i = pos - 1; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        System.out.println("Array after deletion:");

        for (int i = 0; i < n - 1; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[100];

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter position:");
        int pos = sc.nextInt();

        if (pos < 1 || pos > n) {
            System.out.println("Invalid Position");
        } else {
            delete(arr, n, pos);
        }

        sc.close();
    }
    
}
