
public class leetcode1486 {
    
    public static void main(String[] args) {
        int n=4,start=3;
        int[] res=new int[5];
        for(int i=0;i<n;i++){
            res[i]=start;
            start+=2;
        }
        int total=0;
        for(int i=0;i<n;i++){
            total^=res[i];
        }
        System.out.println(total);
    }
    
}