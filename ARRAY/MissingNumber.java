public class MissingNumber {
    
    static int findMissingNumber(int arr[], int n) {
        int total = (n + 1) * (n + 2) / 2;

        for (int i = 0; i < n; i++) {
            total -= arr[i];
        }

        return total;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 5};
        int n = arr.length;

        int missingNumber = findMissingNumber(arr, n);
        System.out.println("The missing number is: " + missingNumber);
    }
    
}
