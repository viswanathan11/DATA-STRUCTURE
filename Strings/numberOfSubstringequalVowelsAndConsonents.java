package Strings;
import java.util.*;
public class numberOfSubstringequalVowelsAndConsonents {
    //find longest substring
    public static boolean isVowel(char c){

        ArrayList<Character> tmp=new ArrayList<>(List.of('a','e','i','o','u'));

        return tmp.contains(c);
    }
    public static boolean isConconent(char c){
        ArrayList<Character> tmp=new ArrayList<>(List.of('a','e','i','o','u'));
        if(c>='a' && c<='z' && !tmp.contains(c)){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str="appleengine";
        int balance=0;
        int res=0;
        for(int i=0;i<str.length();i++){
            if(isVowel(str.charAt(i))) balance++;
            else if(isConconent(str.charAt(i)))balance--;
        }

        System.out.println(res);
        sc.close();
    }
    
}
