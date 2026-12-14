import java.util.*;
public class TopologicalSorting {
    public static void main(String[] args){
        int[][] arr={{1,0},{2,0},{3,1},{3,2}};
        int n=arr.length;
        List<List<Integer>> adjList=new ArrayList<>();
        for(int i=0;i<n;i++){
            adjList.add(new ArrayList<>());
        }

        int[] degree=new int[n];
        for(int i=0;i<n;i++){
            int u=arr[i][1];
            int v=arr[i][0];
            adjList.get(u).add(v);
            degree[v]++;
        }

        Queue<Integer> q=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(degree[i]==0){
                q.offer(i);
            }
        }

        ArrayList<Integer> res=new ArrayList<>();
        while(!q.isEmpty()){
            int size=q.size();

            for(int k=0;k<size;k++){
                int node=q.poll();
                res.add(node);

                for(int ngh:adjList.get(node)){
                    degree[ngh]-=1;

                    if(degree[ngh]==0){
                        q.offer(ngh);
                    }
                }
            }
        }


        for(int i:res){
            System.out.print(i+" ");
        }
    }
}
