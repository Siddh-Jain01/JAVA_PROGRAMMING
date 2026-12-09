import java.util.Scanner;

public class CommonElement {

    static void findCommon(int arr1[], int arr2[], int n, int m) {

        System.out.println("Common Elements:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {

                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first array size:");
        int n = sc.nextInt();

        int arr1[] = new int[n];

        System.out.println("Enter first array elements:");

        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter second array size:");
        int m = sc.nextInt();

        int arr2[] = new int[m];

        System.out.println("Enter second array elements:");

        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        findCommon(arr1, arr2, n, m);

        sc.close();
    }
}