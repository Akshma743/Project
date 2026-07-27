import java.util.*;

class TopologicalSort {
    public static void main(String[] args) {
        int V = 6;
        List<Integer>[] adj = new ArrayList[V];

        for (int i = 0; i < V; i++)
            adj[i] = new ArrayList<>();

        adj[5].add(2);
        adj[5].add(0);
        adj[4].add(0);
        adj[4].add(1);
        adj[2].add(3);
        adj[3].add(1);

        int indegree[] = new int[V];

        for (int i = 0; i < V; i++) {
            for (int node : adj[i]) {
                indegree[node]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            System.out.print(u + " ");

            for (int node : adj[u]) {
                indegree[node]--;
                if (indegree[node] == 0)
                    q.add(node);
            }
        }
    }
}