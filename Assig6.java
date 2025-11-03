import java.util.Scanner;

public class Assig6 {

    static int maxUtility(int W, int[] weight, int[] value, int N) {
        int[][] dp = new int[N + 1][W + 1];
        for (int i = 1; i <= N; i++) {
            for (int w = 1; w <= W; w++) {
                if (weight[i - 1] <= w)
                    dp[i][w] = Math.max(value[i - 1] + dp[i - 1][w - weight[i - 1]], dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }
        return dp[N][W];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of essential items: ");
        int N = sc.nextInt();
        System.out.print("Enter relief truck capacity (in kg): ");
        int W = sc.nextInt();

        int[] weight = new int[N];
        int[] value = new int[N];

        System.out.println("\nEnter weight and utility value for each item:");
        for (int i = 0; i < N; i++) {
            System.out.print("Item " + (i + 1) + " - Weight (kg): ");
            weight[i] = sc.nextInt();
            System.out.print("Item " + (i + 1) + " - Utility value: ");
            value[i] = sc.nextInt();
        }

        int result = maxUtility(W, weight, value, N);
        System.out.println("\n---------------------------------------------");
        System.out.println("Earthquake Relief Optimization Result");
        System.out.println("---------------------------------------------");
        System.out.println("Maximum total utility value that can be carried: " + result);
        System.out.println("---------------------------------------------");
        sc.close();
    }
}