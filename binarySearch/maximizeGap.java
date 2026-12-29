package binarySearch;
import java.util.*;
public class maximizeGap {
static int[][] cloths;
  static int N;
  static int K;
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    N=sc.nextInt();
    K=sc.nextInt();
    
  cloths=new int[N][2];
    
    for(int i=0;i<N;i++){
      cloths[i][0]=sc.nextInt();
      cloths[i][1]=sc.nextInt();
    }
    
    Arrays.sort(cloths);
    int lt=0;
    int rt=Integer.MAX_VALUE;
    while(lt<rt){
        int mid=lt+(rt-lt)/2;
        int cnt=1,till=cloths[0][1]+mid;
        for(int i=1;i<N;i++){
          cnt++;
          till=cloths[i][0]+mid;
        }
        
        if(cnt>=K){
          lt=mid;
        }else{
          rt=mid;
        }
      }


      System.out.println(lt);
  }
}
