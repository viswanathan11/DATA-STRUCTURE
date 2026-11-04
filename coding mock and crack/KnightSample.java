import java.util.Scanner;

public class KnightSample {
    static int[][] res;
    static int[][] dir={{-2,-1},{-2,1},{-1,-2},{-1,2},{1,-2},{1,2},{2,-1},{2,1}};
    public static boolean dfs(int i,int j,int N,int moves){

        if(moves==(N*N)-1){
            return true;
        }

        for(int[] d:dir){
            int x=i+d[0];
            int y=j+d[1];

            if(x>=0&&y>=0&&x<N&&y<N&&res[x][y]==-1){
                res[x][y]=moves+1;
                if(dfs(x,y,N,moves+1)){
                    return true;
                }
                res[x][y]=-1;
            }
        }

        return false;
    } 
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        res=new int[N][N];
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                res[i][j]=-1;
            }
        }

        int sr=sc.nextInt();
        int scl=sc.nextInt();
        res[sr][scl]=0;
        int moves=0;
        if(dfs(sr,scl,N,moves)){
            System.out.println("Valid Knight sequence");
            for(int i=0;i<N;i++){
                for(int j=0;j<N;j++){
                    System.out.print(res[i][j]+" ");
                }
                System.out.println();
            }
        }else{
            System.out.println("No valid sequence");
        }
    }
}
