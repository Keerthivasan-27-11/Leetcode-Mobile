
public class leetcode1877 {
    
    public static void main(String[] args) {
        int[] nums={3,5,4,2,4,6};
        int max=0;
        for(int i=0;i<nums.length-1;i++){
            if(max<(nums[i]+nums[i+1])){
                max=nums[i]+nums[i+1];
            }
        }
        System.out.println(max);
    }
    
}