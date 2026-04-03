
public class dij {

    static final int V = 4;   // number of vertices

    // Function to find vertex with minimum distance
    int minDistance(int dist[], boolean visited[]) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < V; i++) {
            if (visited[i] == false && dist[i] < min) {
                min = dist[i];
                minIndex = i;
            }
        }

        return minIndex;
    }

    // Dijkstra Algorithm Function
    void dijkstra(int graph[][], int src) {

        int dist[] = new int[V];        // distance array
        boolean visited[] = new boolean[V];  // visited array

        // initialize arrays
        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }

        // distance of source node
        dist[src] = 0;

        // main loop
        for (int count = 0; count < V - 1; count++) {

            int u = minDistance(dist, visited); // find minimum distance vertex
            visited[u] = true;

            // update distance of adjacent vertices
            for (int v = 0; v < V; v++) {

                if (!visited[v] && graph[u][v] != 0 &&
                        dist[u] != Integer.MAX_VALUE &&
                        dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        // print result
        System.out.println("Vertex \t Distance from Source");

        for (int i = 0; i < V; i++) {
            System.out.println(i + "\t\t" + dist[i]);
        }
    }

    // main method
    public static void main(String[] args) {

        int graph[][] = {
                {0, 2, 4, 0},
                {2, 0, 0, 3},
                {4, 0, 0, 1},
                {0, 3, 1, 0}
        };

        dij obj = new dij();
        obj.dijkstra(graph, 0);   // source node = 0
    }
}