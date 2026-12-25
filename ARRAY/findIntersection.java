import java.util.Scanner;
public class findIntersection {
    


    static void printIntersection(int arr1[], int arr2[]) {

        System.out.println("Common elements:");

        for (int i = 0; i < arr1.length; i++) {

            boolean found = false;

            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {

                boolean duplicate = false;

                for (int k = 0; k < i; k++) {
                    if (arr1[i] == arr1[k]) {
                        duplicate = true;
                        break;
                    }
                }

                if (!duplicate) {
                    System.out.print(arr1[i] + " ");
                }
            }
        }
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter first array size: ");
            int n = sc.nextInt();

            int arr1[] = new int[n];

            System.out.println("Enter first array elements:");

            for (int i = 0; i < n; i++) {
                arr1[i] = sc.nextInt();
            }

            System.out.print("Enter second array size: ");
            int m = sc.nextInt();

            int arr2[] = new int[m];

            System.out.println("Enter second array elements:");

            for (int i = 0; i < m; i++) {
                arr2[i] = sc.nextInt();
            }

            printIntersection(arr1, arr2);
        }
    }

    
}
