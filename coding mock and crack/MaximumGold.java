public class MaximumGold {
    static int[][] grid;
    static int R,C;
    static boolean[][] visited;
    static int dir[][]={{1,0},{0,1},{-1,0},{0,-1}};
    static int max;
    public static void dfs(int i,int j,int gold){
        
        if(i<0 || j<0 ||i>=R||j>=C||visited[i][j]){
            return;
        }

        visited[i][j]=true;
        gold+=grid[i][j];
        max=Integer.max(max,gold);
        for(int [] d:dir){
            int x=i+d[0];
            int y=j+d[1];
            dfs(x,y,gold);
        }

        visited[i][j]=false;
    }
    public static void main(String[] args) {
        grid = new int[][]{
                {1, 0, 7},
                {2, 0, 6},
                {3, 4, 5},
                {0, 3, 0},
                {9, 0, 20}
        };

        R = grid.length;
        C = grid[0].length;
        visited = new boolean[R][C];
        max = Integer.MIN_VALUE;

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (grid[i][j] != 0) {
                    dfs(i, j, grid[i][j]);
                }
            }
        }

        System.out.println(max);
    }
}
