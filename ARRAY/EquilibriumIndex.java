import java.util.Scanner;

class EquilibriumIndex {

    static int equilibriumIndex(int arr[], int n) {

        int totalSum = 0;
        int leftSum = 0;

        for (int i = 0; i < n; i++) {
            totalSum += arr[i];
        }

        for (int i = 0; i < n; i++) {

            totalSum -= arr[i];

            if (leftSum == totalSum) {
                return i;
            }

            leftSum += arr[i];
        }

        return -1;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = equilibriumIndex(arr, n);

        if (result == -1) {
            System.out.println("Equilibrium Index Not Found");
        } else {
            System.out.println("Equilibrium Index = " + result);
        }

        sc.close();
    }
}
}
