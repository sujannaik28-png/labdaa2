import java.util.Scanner;

public class p2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] weight = new int[n + 1];
        int[] value = new int[n + 1];

        System.out.println("Enter weights of items:");
        for (int i = 1; i <= n; i++) {
            weight[i] = sc.nextInt();
        }

        System.out.println("Enter values of items:");
        for (int i = 1; i <= n; i++) {
            value[i] = sc.nextInt();
        }

        System.out.print("Enter capacity of knapsack: ");
        int W = sc.nextInt();

        int[][] dp = new int[n + 1][W + 1];

        // Knapsack Logic
        for (int i = 1; i <= n; i++) {

            for (int w = 1; w <= W; w++) {

                if (weight[i] <= w) {

                    dp[i][w] = Math.max(
                            value[i] + dp[i - 1][w - weight[i]],
                            dp[i - 1][w]);

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("\nMaximum Value = " + dp[n][W]);

        System.out.println("Selected Items:");

        int w = W;

        for (int i = n; i > 0 && w > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                System.out.println("Item " + i);

                w = w - weight[i];
            }
        }

        sc.close();
    }
}