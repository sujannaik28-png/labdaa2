 import java.util.Scanner;

public class p6 {

    static int n;
    static int[][] cost;
    static boolean[] visited;

    static int minCost = Integer.MAX_VALUE;

    static int[] path;
    static int[] bestPath;

    // Function to find minimum cost
    static void tsp(int city, int count, int totalCost) {

        // If all cities visited and return to start
        if (count == n && cost[city][0] > 0) {

            int total = totalCost + cost[city][0];

            // Update minimum cost
            if (total < minCost) {

                minCost = total;

                // Store best path
                for (int i = 0; i < n; i++) {
                    bestPath[i] = path[i];
                }

                bestPath[n] = 0;
            }

            return;
        }

        // Visit next city
        for (int i = 0; i < n; i++) {

            if (!visited[i] && cost[city][i] > 0) {

                visited[i] = true;

                path[count] = i;

                tsp(i,
                    count + 1,
                    totalCost + cost[city][i]);

                visited[i] = false;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        n = sc.nextInt();

        cost = new int[n][n];
        visited = new boolean[n];

        path = new int[n];
        bestPath = new int[n + 1];

        System.out.println("Enter cost matrix:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                cost[i][j] = sc.nextInt();
            }
        }

        visited[0] = true;

        path[0] = 0;

        tsp(0, 1, 0);

        System.out.println("\nMinimum Delivery Cost = " + minCost);

        System.out.print("Path: ");

        for (int i = 0; i <= n; i++) {

            System.out.print((bestPath[i] + 1) + " ");
        }

        sc.close();
    }
} 
