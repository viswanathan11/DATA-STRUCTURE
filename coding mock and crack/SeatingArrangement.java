import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class SeatingArrangement {
    static int[] employee;
    static  int N;
    static boolean[] visited;
    static boolean[][] restricted;

    public static boolean generate(List<Integer> res){
        if(res.size()==N){
            return true;
        }


        for(int i=0;i<N;i++){
            if(!visited[i]){


                if(!res.isEmpty()){
                    //get last seat
                    int prev=res.get(res.size()-1);

                    if(restricted[prev][i]){
                        //previous seat is restricted so continue
                        continue;
                    }
                }

                res.add(i);
                visited[i]=true;

                if(generate(res)){
                    return true;
                }
                //backtrack
                res.remove(res.size()-1);
                visited[i]=false;
            }
        }

        return false;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number of employee: ");
        N=sc.nextInt();

        employee=new int[N];
        visited=new boolean[N];
        restricted=new boolean[N][N];

        //<EmployeeId : index >
        HashMap<Integer,Integer> hsp=new HashMap<>();

        System.out.println("Enter employee ids: ");
        for(int i=0;i<N;i++){
            employee[i]=sc.nextInt();

            hsp.put(employee[i],i);
        }

        System.out.print("Eneter number of restricted ids: ");
        int t=sc.nextInt();
        System.out.println("Enter Restricted Ids: ");
        for(int i=0;i<t;i++){
            int a=sc.nextInt();
            int b=sc.nextInt();

            int x=hsp.get(a);
            int y=hsp.get(b);

            restricted[x][y]=true;
            restricted[y][x]=true;
        }

        List<Integer> seating=new ArrayList<>();
        if(generate(seating)){

            System.out.println("Valid arrangements: ");
            for(int i:seating){
                System.out.print(employee[i]+" ");
            }
        }else{
            System.out.println("No valid arrangement");
        }
    }
}
