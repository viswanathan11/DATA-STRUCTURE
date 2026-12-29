import java.util.*;
public class BellmanFordAlgorithm {
    public static void main(String[] args) {
        int[][] edges = {
                { 0, 1, 6 },
                { 0, 2, 7 },
                { 1, 2, -2 },
                { 1, 3, 5 },
                { 2, 3, -4 },
                { 2, 4, 8 },
                { 3, 4, 2 },
                { 4, 5, 1 },
                { 5, 3, -3 }, 
                { 5, 6, 4 },
                { 6, 7, -2 },
                { 7, 5, -1 }, 
                { 8, 9, -5 }, 
                { 9, 8, 2 }
        };
        int V=10;
        int src=0;


        int[] dist=new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src] = 0;

        
        for (int i = 0; i < V - 1; i++) {
            for (int[] t : edges) {
                int u = t[0];
                int v = t[1];
                int edgeCost = t[2];

                if (dist[u] != Integer.MAX_VALUE && dist[u] + edgeCost < dist[v]) {
                    dist[v] = dist[u] + edgeCost;
                }
            }
        }


        for (int i : dist) {
            System.out.print(i + " ");
        }
    }
}
