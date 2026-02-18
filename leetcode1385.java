
public class leetcode1385 {
    
    public static void main(String[] args) {
        int[] arr1={2,1,100,3};
        int[] arr2={-5,-2,10,-3,7};int d=6;
        int count=0;
        for(int i=0;i<arr1.length;i++){
            int a=0;
            for(int j=0;j<arr2.length;j++){
                if(Math.abs((arr1[i]-arr2[j]))<=d){
                    a++;
                }
            }
            if(a>0){
                count=i;
            }
        }
        System.out.println(count);
    }
    
}