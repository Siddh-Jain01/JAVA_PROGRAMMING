import java.util.Scanner;

public class LinearSearch {

    static int search(int arr[], int key) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {
                return i;
            }
        }

        return -1;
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

        System.out.println("Enter element to search:");
        int key = sc.nextInt();

        int result = search(java.util.Arrays.copyOf(arr, n), key);

        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at position: " + (result + 1));
        }

        sc.close();
    }
}