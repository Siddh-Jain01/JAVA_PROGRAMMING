 import java.util.Scanner;
  public class findLongestSequence {
 
    static void printLongestIncreasingSequenceLength(int arr[]) {

        int currentLength = 1;
        int maxLength = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > arr[i - 1]) {
                currentLength++;
            } else {
                currentLength = 1;
            }

            if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        }

        System.out.println("Longest increasing sequence length: " + maxLength);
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

            printLongestIncreasingSequenceLength(arr);
        }
    }

    
}
