import java.util.*;
public class leetcode2657 {
    
    public static void main(String[] args) {
        int[] A={1,3,};
        int[] B={3,1,2,4};
        HashSet<Integer> h=new HashSet<>();
        int[] res=new int[A.length];
        if(A.length==1){
            res[0]=A[0];
        }
        else{
        for(int i=0;i<A.length;i++){
            int a=0,b=0;
            for(int j=0;j<A.length;j++){
                if(A[j]==i){
                    a++;
                }
                if(B[j]==i){
                    b++;
                }
            }
            if(a==1&&b==1){
                h.add(A[i]);
            }else{
                h.add(0);
            }
        }int count=0;
        for(Integer i:h){
            res[count++]=i;
        }}
        for(int i=0;i<A.length;i++){
        System.out.println(res[i]);}
    }
    
}