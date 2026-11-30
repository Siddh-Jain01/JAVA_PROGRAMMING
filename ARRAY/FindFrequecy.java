public class FindFrequecy {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5, 2};
        int target = 2;
        int frequency = findFrequency(arr, target);
        System.out.println("Frequency of " + target + " is: " + frequency);
    }

    public static int findFrequency(int[] arr, int target) {
        int count = 0;
        for (int num : arr) {
            if (num == target) {
                count++;
            }
        }
        return count;
    }
    
}
