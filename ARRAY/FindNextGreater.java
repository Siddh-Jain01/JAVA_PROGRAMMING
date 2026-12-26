import java.util.Scanner;
public class FindNextGreater {
  


    static void findNextGreater(int arr[]) {

        for (int i = 0; i < arr.length; i++) {

            int next = -1;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] > arr[i]) {
                    next = arr[j];
                    break;
                }
            }

            System.out.println(arr[i] + " -> " + next);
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

            System.out.println("Enter array elements:");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            findNextGreater(arr);
        }
    }

    
}
