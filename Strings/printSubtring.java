package Strings;
import java.util.*;
public class printSubtring {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String a="appleengine";

        HashMap<Character,HashSet<Integer>> hsp=new HashMap<>();

        char[] ch=a.toCharArray();
        int count=0;
        for(int i=0;i<ch.length;i++){
            if(!hsp.containsKey(ch[i])){
                HashSet<Integer> idx=new HashSet<>();
                idx.add(i);
                hsp.put(ch[i],idx);
            }else{
                if(hsp.get(ch[i]).size()>1)count+=hsp.get(ch[i]).size();
                hsp.get(ch[i]).add(i);
            }
        }


        System.out.println(count);
    }
}
