
import java.util.*;

public class FloydWarshell {
    public static void main(String[] args) {
        int[][] edges = {
                { 0, 1, 5 },
                { 0, 3, 10 },
                { 1, 2, 3 },
                { 2, 3, 1 }
        };

        int v = 4;
        int[][] dist = new int[v][v];

        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                if (i == j)
                    dist[i][j] = 0;
                else
                    dist[i][j] = Integer.MAX_VALUE;
            }
        }

        for (int i = 0; i < edges.length; i++) {
            int U = edges[i][0];
            int V = edges[i][1];
            int wt = edges[i][2];
            dist[U][V] = wt;
        }

        for (int k = 0; k < v; k++) {
            for (int src = 0; src < v; src++) {
                for (int dst = 0; dst < v; dst++) {
                    // via
                    if(dist[src][k]!=Integer.MAX_VALUE && dist[k][dst]!=Integer.MAX_VALUE)
                    dist[src][dst] = Math.min(dist[src][dst], dist[src][k] + dist[k][dst]);
                }
            }
        }

        for (int i = 0; i < v; i++) {
            System.out.println("From City: " + i);

            for (int j = 0; j < v; j++) {
                System.out.print(" to city " + j + ": " + dist[i][j]);
            }
            System.out.println();
        }
    }
}
