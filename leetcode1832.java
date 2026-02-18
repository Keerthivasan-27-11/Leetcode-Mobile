import java.util.*;
public class leetcode1832 {
    
    public static void main(String[] args) {
        String sentence="leetcode";
        int count=0;boolean b=false;
        HashSet<String> h=new HashSet<>();
        for(int i=0;i<sentence.length();i++){
            String c=sentence.substring(i,i+1);
        for(char ch ='a';ch<='z';ch++){
            String c1=Character.toString(ch);
            if(c1.equals(c1.toUpperCase())){
                break;
            }
            h.add(c);
        }
        }
        if(h.size()==26){
            b=true;
        }
        for(String s:h){
        System.out.println(s);}
    }
}