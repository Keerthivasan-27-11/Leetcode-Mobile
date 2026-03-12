import java.util.*;import java.lang.*;
public class leetcode1545 {
    
    public static void main(String[] args) {
        int n=3,k1=1;
        String s="00011110",str="",s1="0";
       StringBuilder str1 = new StringBuilder(s);
        for(int i=2;i<=n;i++){
            StringBuilder sb1 = new StringBuilder(s1);
            for(int k=0;k<s.length();k++){
            if(s.substring(k,k+1).equals("1")){
                str1.setCharAt(k,'0');}
            else{
             str1.setCharAt(k,'1');
            }
        }
            /*str=sb1.toString();
            System.out.println(str);
            s1 = s1 + "1" + str1.reverse(str);*/
        }
        System.out.println(str1);
    }
    
}