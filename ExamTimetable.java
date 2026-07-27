import java.util.*;

public class ExamTimetable {

    static boolean isBipartite(int[][] graph, int V) {

        int[] color = new int[V];
        Arrays.fill(color, -1);

        Queue<Integer> queue = new LinkedList<>();

        for (int start = 0; start < V; start++) {

            if (color[start] == -1) {

                color[start] = 0;
                queue.add(start);

                while (!queue.isEmpty()) {

                    int u = queue.poll();

                    for (int v = 0; v < V; v++) {

                        if (graph[u][v] == 1) {

                            if (color[v] == -1) {
                                color[v] = 1 - color[u];
                                queue.add(v);
                            }
                            else if (color[v] == color[u]) {
                                return false;
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[][] graph = {
                {0,1,0,1},
                {1,0,1,0},
                {0,1,0,1},
                {1,0,1,0}
        };

        if(isBipartite(graph,4))
            System.out.println("Feasible Exam Timetable Exists");
        else
            System.out.println("Feasible Exam Timetable Does Not Exist");
    }
}