
public class leetcode2529 {
    
    public static void main(String[] args) {
        int[] nums = {-2,-1,-1,1,2,3};
        int ec=0,oc=0,zc=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                ec++;
            }else if(nums[i]==0){
                zc++;
            }
            else{
                oc++;
            }
        }
        System.out.println(Math.max(ec,oc));
    }
    
}