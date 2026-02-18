import java.util.*;
public class leetcode2089 {
    public static void main(String[] args) {
        int n=1,k=5,n1=1,k1=1,nk=1;
        for(int i=1;i<=n;i++){
            n1*=i;
        }for(int i=1;i<=k;i++){
            k1*=i;
        }
        for(int i=1;i<=Math.abs(n-k);i++){
            nk*=i;
        }
        System.out.println(n1/(k1*nk));
    }
    
}