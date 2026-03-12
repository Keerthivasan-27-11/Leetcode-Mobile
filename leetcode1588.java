import java.util.*;
public class leetcode1588 {
    
    public static void main(String[] args) {
        int[] arr={1024,512,256,128,64,32,16,8,4,2,1};
        int[] r=new int[arr.length];
        int[] r1=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            int a =0;
            String st=Integer.toBinaryString(arr[i]);
            for(int j=0;j<st.length();j++){
                if(st.substring(j,j+1).equals("1")){
                    a++;
                }
            }
            r[i]=a;
            r1[i]=arr[i];
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(r[j]>r[j+1]){
                    int a=r[j];
                    r[j]=r[j+1];
                    r[j+1]=a;
                    int b=r1[j];
                    r1[j]=r1[j+1];
                    r1[j+1]=b;
                }
                else if(r[j]==r[j+1]){
                    if(r1[j]>r1[j+1]){
                        int a=r[j];
                    r[j]=r[j+1];
                    r[j+1]=a;
                    int b=r1[j];
                    r1[j]=r1[j+1];
                    r1[j+1]=b;
                    }
                }
            }
        }
        for(int i=0;i<arr.length;i++){
        System.out.println(r1[i]);
    }}
    
}