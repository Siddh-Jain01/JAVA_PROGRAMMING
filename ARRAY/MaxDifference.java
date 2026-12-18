public class MaxDifference {
    
    public static int maxDifference(int arr[]) {
        int maxDiff = -1;
        int minElement = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > minElement) {
                maxDiff = Math.max(maxDiff, arr[i] - minElement);
            } else {
                minElement = arr[i];
            }
        }

        return maxDiff;
    }

    public static void main(String[] args) {
        int arr[] = {2, 3, 10, 6, 4, 8, 1};
        int result = maxDifference(arr);
        System.out.println("Maximum difference: " + result);
    }
    
}
