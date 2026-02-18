
public class leetcode1748 {
    
    public static void main(String[] args) {
        int[] nums={9,1};
        int a=0;
        if((nums.length)==1){
            a+=nums[0];
        }else{
        for(int i=0;i<nums.length;i++){
            int k=0;
            for(int j=0;j<nums.length;j++){
                if(i==j){
                    continue;
                }
                if(nums[i]==nums[j]){
                    k=-1;
                    break;
                }else{
                    k++;
                }
            }
        if(k>=1){
            a+=nums[i];
            System.out.println(a+" "+nums[i]);
        }}}
       System.out.println(a);
    }
    
}