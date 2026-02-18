import java.util.*;
import java.lang.*;
public class leetcode2396 {
    public static void main(String[] args) {
        int a=1;
        String s="abcd";
        String st="";
        for(int i=0;i<s.length();i++){
            String str=s.substring(i,i+1);
            for(int j=0;j<s.length();j++){
            String n=st.substring(0);
            if(st.equals(str)){
                a++;
                st="";
            }
            else{
                st+=str;
            }
        }}
        System.out.print(a+" "+st);
    }
}
