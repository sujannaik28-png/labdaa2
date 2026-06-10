import java.util.Scanner;

class BellmanFordInteractive {

    // Edge class
    static class Edge {

        int source, destination, weight;

        Edge(int s, int d, int w) {
            source = s;
            destination = d;
            weight = w;
        }
    }

    // Relaxation Method
    static void relax(Edge edge, int[] dist) {

        int u = edge.source;
        int v = edge.destination;
        int w = edge.weight;

        if (dist[u] != 99999 &&
            dist[u] + w < dist[v]) {

            dist[v] = dist[u] + w;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input vertices
        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();

        // Input edges
        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        Edge[] edges = new Edge[E];

        // Edge input
        System.out.println("Enter source, destination and weight:");

        for (int i = 0; i < E; i++) {

            int s = sc.nextInt();
            int d = sc.nextInt();
            int w = sc.nextInt();

            edges[i] = new Edge(s, d, w);
        }

        // Source vertex
        System.out.print("Enter source vertex: ");
        int src = sc.nextInt();

        // Distance array
        int[] dist = new int[V];

        // Initialize distances
        for (int i = 0; i < V; i++) {
            dist[i] = 99999;
        }

        dist[src] = 0;

        // Bellman-Ford Algorithm
        // Relax all edges V-1 times

        for (int i = 1; i < V; i++) {

            for (int j = 0; j < E; j++) {

                relax(edges[j], dist);
            }
        }

        // Check Negative Weight Cycle
        boolean negativeCycle = false;

        for (int j = 0; j < E; j++) {

            int u = edges[j].source;
            int v = edges[j].destination;
            int w = edges[j].weight;

            if (dist[u] != 99999 &&
                dist[u] + w < dist[v]) {

                negativeCycle = true;
            }
        }

        // Output
        if (negativeCycle) {

            System.out.println("\nGraph contains Negative Weight Cycle");

        } else {

            System.out.println("\nShortest distances from source:");

            for (int i = 0; i < V; i++) {

                System.out.println(src + " -> " + i + " = " + dist[i]);
            }
        }

      
        sc.close();
    }
}