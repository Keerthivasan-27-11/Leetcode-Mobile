
public class leetcode977 {
    
    public static void main(String[] args) {int[] nums={-4,-1,0,3,10};
        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-1;j++){
                if(nums[j]>nums[j+1]){
                    int s=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=s;
                }
            }
        }
        
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
        }
    }
    
}