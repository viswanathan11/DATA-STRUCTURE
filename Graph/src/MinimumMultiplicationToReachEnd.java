import java.util.*;
public class MinimumMultiplicationToReachEnd {
    public static void main(String[] args){
        int start=7;
        int end=66175;
        int[] arr={3,4,65};
        Queue<Integer> q=new ArrayDeque<>();
        q.offer(start);
        int mod=1_00_000;
        int[] dist = new int[mod];
        Arrays.fill(dist, -1);
        dist[start] = 0;

        while (!q.isEmpty()) {
            int currValue = q.poll();

            if (currValue == end) {
                System.out.println(dist[currValue]);
                return;
            }

            for (int factor : arr) {
                int nextValue = (int)((long) factor * currValue%mod);

                if (dist[nextValue] == -1) {
                    dist[nextValue] = dist[currValue] + 1;
                    q.offer(nextValue);
                }
            }
        }
        
        System.out.println(-1);
    }
}
