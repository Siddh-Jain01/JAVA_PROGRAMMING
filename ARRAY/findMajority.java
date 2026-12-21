 import java.util.Scanner;
public class findMajority {
   

    static void findMajorityElement(int arr[]) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            int count = 0;

            for (int j = 0; j < n; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > n / 2) {
                System.out.println("Majority Element: " + arr[i]);
                return;
            }
        }

        System.out.println("No Majority Element");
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

            findMajorityElement(arr);
        }
    }

    
}
