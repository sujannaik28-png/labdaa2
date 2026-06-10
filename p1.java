import java.util.Scanner;

public class p1 {

    final static int INF = 99999;

    // Function to implement Floyd Warshall Algorithm
    void floydWarshall(int graph[][], int V) {

        int dist[][] = new int[V][V];

        // Copy input matrix into dist matrix
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        // Floyd Warshall Algorithm
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {

                    if (dist[i][k] != INF &&
                        dist[k][j] != INF &&
                        dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        printSolution(dist, V);
    }

    // Function to print shortest distance matrix
    static void printSolution(int dist[][], int V) {

        System.out.println("\nShortest Distance Matrix:");

        for (int i = 0; i < V; ++i) {
            for (int j = 0; j < V; ++j) {

                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + "   ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();

        int graph[][] = new int[V][V];

        System.out.println("\nEnter adjacency matrix:");
        System.out.println("Use 99999 for INF (no direct edge)");

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        p1 fw = new p1();
        fw.floydWarshall(graph, V);

        sc.close();
    }
}