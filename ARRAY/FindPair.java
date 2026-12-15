import java.util.Scanner;

public class FindPair {


    static void findPair(int arr[], int target) {

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {

                    System.out.println("Pair found: "
                            + arr[i] + " and " + arr[j]);
                    return;
                }
            }
        }

        System.out.println("No pair found");
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter array size: ");
            int n = sc.nextInt();

            int arr[] = new int[n];

            System.out.println("Enter array elements:");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            System.out.print("Enter target sum: ");
            int target = sc.nextInt();

            findPair(arr, target);
        }
    }
}
    

