import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class DjkstransAlgorithm {
    public static void main(String[] args) {
    int[][] edges = {
    {0, 1, 4},
    {0, 2, 2},
    {1, 2, 5},
    {1, 3, 10},
    {2, 4, 3},
    {4, 3, 4},
    {3, 5, 11}
};

    int V=6;
    int E=7;

    int[] dist=new int[V];

List<List<int[]>> adjList=new ArrayList<>();
for(int i=0;i<V;i++) adjList.add(new ArrayList<>());

for(int i=0;i<E;i++){
    int u=edges[i][0];
    int v=edges[i][1];
    int c=edges[i][2];

    adjList.get(u).add(new int[]{v,c});
    }
    Arrays.fill(dist,Integer.MAX_VALUE);

    PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
    pq.offer(new int[]{0,0});
    dist[0]=0;
    while(!pq.isEmpty()){

        int[] curr=pq.poll();
        int u=curr[0];
        for(int[] ngh:adjList.get(curr[0])){
            int v=ngh[0];
            int w=ngh[1];
            if(dist[u]+w<dist[v]){
                dist[v]=dist[u]+w;
                pq.offer(new int[]{v,dist[v]});
            }
        }
    }


    Arrays.stream(dist).forEach(x->System.out.print(x+" "));
    }
}
