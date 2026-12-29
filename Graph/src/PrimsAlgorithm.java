import java.util.*;
public class PrimsAlgorithm {
    public static void main(String[] args) {
        int V = 5;

        // Each row represents {source, destination, weight}
        int[][] edges = {
                { 0, 1, 2 },
                { 0, 3, 6 },
                { 1, 2, 3 },
                { 1, 3, 8 },
                { 1, 4, 5 },
                { 2, 4, 7 },
                { 3, 4, 9 }
        };

        int E = edges.length;

        List<List<int[]>> adjList = new ArrayList<>();

        for (int i = 0; i <= V; i++)
            adjList.add(new ArrayList<>());
        
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            int wt = e[2];

            adjList.get(u).add(new int[] { v, wt });
            adjList.get(v).add(new int[] { u, wt });
        }

        List<int[]> mst = new ArrayList<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        pq.offer(new int[] { 1,-1, 0 });
        boolean[] visited=new boolean[V];
        int ans=0;
        while(!pq.isEmpty()){
            int[] curr=pq.poll();
            int u = curr[0];
            int parent = curr[1];
            if(visited[u]) continue;
            int currD=curr[2];
            visited[u]=true;
            ans += currD;
            if(parent!=-1)mst.add(new int[] {parent,u});

            for(int[] ngh:adjList.get(u)){
                int v=ngh[0];
                int cost=ngh[1];

                if(!visited[v]){
                    pq.offer(new int[]{v,u,cost});
                }
            }
        }


        System.out.println("Total cost: " + ans);
        
        System.out.println("mst: ");
        for (int i[] : mst) {
            int u = i[0];
            int v = i[1];

            System.out.println(u + " " + v);
        }
    }
    
}
