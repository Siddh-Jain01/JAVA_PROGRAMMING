public class SumOfPostiveNegative {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, -4, 5};
        int positiveSum = 0;
        int negativeSum = 0;

        for (int num : arr) {
            if (num > 0) {
                positiveSum += num;
            } else if (num < 0) {
                negativeSum += num;
            }
        }

        System.out.println("Sum of positive numbers: " + positiveSum);
        System.out.println("Sum of negative numbers: " + negativeSum);
    }
    
}
