import java.util.*;

public class p6 {

    static int n, min = Integer.MAX_VALUE;
    static int[][] cost;
    static boolean[] vis;
    static int[] path, best;

    static void tsp(int city, int count, int sum) {

        if (count == n) {
            if (cost[city][0] > 0 && sum + cost[city][0] < min) {

                min = sum + cost[city][0];

                for (int i = 0; i < n; i++)
                    best[i] = path[i];

                best[n] = 0; // return to source
            }
            return;
        }

        for (int i = 0; i < n; i++) {
            if (!vis[i] && cost[city][i] > 0) {
                vis[i] = true;
                path[count] = i;

                tsp(i, count + 1, sum + cost[city][i]);

                vis[i] = false;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        n = sc.nextInt();

        cost = new int[n][n];
        vis = new boolean[n];
        path = new int[n];
        best = new int[n + 1];

        System.out.println("Enter cost matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                cost[i][j] = sc.nextInt();

        vis[0] = true;
        path[0] = 0;

        tsp(0, 1, 0);

        System.out.println("\nMinimum Cost = " + min);

        System.out.print("Best Path = ");
        for (int i = 0; i <= n; i++)
            System.out.print(best[i] + " ");

        sc.close();
    }
}