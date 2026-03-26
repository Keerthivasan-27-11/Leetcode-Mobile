
public class leetcodeweekly42 {
    
    public static void main(String[] args) {
        int[] nums={4,2,3};
        int count = 0;
        int j=1;
        int n=5;
        do{
            int a =0;
            for(int i=0;i<=n;i++){
                int b=1,c=0;
                for(int j1=i;j1<Math.min(n,i+j);j1++){
                    c++;
                    System.out.print(j1+1);
                    a=j1;
                }
                
               /* if(c==1){
                    count++;
                }
                else{
                for(int k=0;k<nums.length;k++){
                    if(b==nums[k]){
                    count++;
                //System.out.println('d');
                }
                }
                }*/
                System.out.println();
                if(a==n-1){
                        break;
                }
            }
            j++;
        }while(j!=n);
       /* int d =0;
        for(int i=0;i<nums.length;i++){
            d|=nums[i];
        }
        for(int i=0;i<nums.length;i++){
        if(d==target){
            count++;
        }}*/
        System.out.println("Hello, World!"+count);
    }
    
}