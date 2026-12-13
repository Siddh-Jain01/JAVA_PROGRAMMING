public class findFirstRepeating {
    public static void main(String[] args) {
        int[] arr = {10, 5, 3, 4, 3, 5, 6};

        int firstRepeatingElement = -1;
        int minIndex = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    if (j < minIndex) {
                        minIndex = j;
                        firstRepeatingElement = arr[i];
                    }
                    break;
                }
            }
        }

        if (firstRepeatingElement != -1) {
            System.out.println("First Repeating Element: " + firstRepeatingElement);
        } else {
            System.out.println("No Repeating Elements Found");
        }
    }
    
}
