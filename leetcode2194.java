import java.util.*;
public class leetcode2194 {
    
    public static void main(String[] args) {
        String s="A1:F1";
        int a=Integer.parseInt(s.substring(1,2)),b=Integer.parseInt(s.substring(4,5));
        String[] r=new String[a*b];
        List<String> lis=new ArrayList<>();
        char st=s.charAt(0),st2=s.charAt(3),ch='K';
        for(ch='A';ch<='Z';++ch){
            if(ch>=st && ch<=st2){
                for(int i=a;i<=b;i++){
                lis.add(Character.toString(ch)+i);}
            }
        }
        for(String w:lis){
            System.out.println(w);
        }
    }
    
}