import java.util.Scanner;

public class findProduct {

    static void calculateProduct(int arr[]) {

        long product = 1;

        for (int i = 0; i < arr.length; i++) {
            product = product * arr[i];
        }

        System.out.println("Product of array elements: " + product);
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

            System.out.println("Enter array elements:");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            calculateProduct(arr);
        }
    }
}