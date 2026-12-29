import java.util.*;
public class DetecNegativeCycle {
    public static void main(String[] args) {
        int V = 6;
        int src = 0;

        int[][] edges = {
                { 0, 1, 4 },
                { 1, 2, -2 },
                { 2, 3, 3 },
                //{ 3, 1, -2 },
                { 4, 5, -5 },
                { 5, 4, 2 }
        };

        boolean isNegativeCycle = false;
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        for (int i = 0; i < V - 1; i++) {
            for (int j = 0; j < edges.length; j++) {
                int u = edges[j][0];
                int v = edges[j][1];
                int edgecost = edges[j][2];

                if (dist[u] != Integer.MAX_VALUE && dist[u] + edgecost < dist[v]) {
                    dist[v] = dist[u] + edgecost;
                }
            }
        }


        //detec negative edge
        for (int j = 0; j < edges.length; j++) {
            int u = edges[j][0];
            int v = edges[j][1];
            int edgecost = edges[j][2];
            if (dist[u] != Integer.MAX_VALUE && dist[u] + edgecost < dist[v]) {
                isNegativeCycle = true;
                break;
            }
        }

        System.out.println(isNegativeCycle ? "Negative cycle detected" : "Negatice cycle not detected");
    }
}
