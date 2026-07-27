import java.util.*;

public class MinimumVertexCover {
    static final int V = 7;
    static LinkedList<Integer>[] graph = new LinkedList[V];

    static void addEdge(int u, int v) {
        graph[u].add(v);
        graph[v].add(u);
    }

    static void printVertexCover() {
        boolean[] visited = new boolean[V];

        for (int u = 0; u < V; u++) {
            if (!visited[u]) {
                for (int v : graph[u]) {
                    if (!visited[v]) {
                        visited[u] = true;
                        visited[v] = true;
                        break;
                    }
                }
            }
        }

        System.out.println("Vertices in Vertex Cover:");
        for (int i = 0; i < V; i++) {
            if (visited[i])
                System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {

        for (int i = 0; i < V; i++)
            graph[i] = new LinkedList<>();

        addEdge(0,1);
        addEdge(0,2);
        addEdge(1,3);
        addEdge(3,4);
        addEdge(4,5);
        addEdge(5,6);

        printVertexCover();
    }
}