import java.lang.*;
public class leetcode1680 {
    
    public static void main(String[] args) {
        int n=42;
        String st="";
        for(int i=1;i<=n;i++){
            st+=Integer.toBinaryString(i);
        }
       // System.out.println(st);
        int b=0;long k=0;
        for(int i=st.length()-1;i>-1;i--){
            k+=Integer.parseInt(st.substring(i,i+1))*Math.pow(2,b);
            b++;
        }
        System.out.println(k);
        int a=(int)(Math.pow(10,9)+7);
        System.out.println(k%a);
    }
    
}