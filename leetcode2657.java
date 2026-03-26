
public class leetcode2657 {
    
    public static void main(String[] args) {
        int[] A = {2,3,1}, B = {3,1,2};
        int[] res = new int[A.length];
        for(int i=0;i<A.length;i++){
            int a =0,b=0;
            for(int k=0;k<=i;k++){
            for(int j=0;j<=i;j++){
                if(A[k]==B[j]){
                    a++;
                }
            }}
            res[i]=a;
        }
        for(int i=0;i<res.length;i++){
            System.out.println(res[i]);
        }
        System.out.println("Hello,World!");
    }
    
}