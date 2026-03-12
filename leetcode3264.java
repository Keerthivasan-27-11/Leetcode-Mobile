
public class leetcode3264 {
    
    public static void main(String[] args) {
        int[] nums={1,2};int k = 3, multiplier = 4;
        int count=0;
        do{
            int min=0,a=0;
            for(int i=0;i<nums.length;i++){
                if(i==0){
                    min=nums[i];
                }else if(min>nums[i]){
                    min=nums[i];
                a=i;
                }
            }
            count++;
            nums[a]*=multiplier;
        }while(count!=k);
        for(int i=0;i<nums.length;i++){
        System.out.println(nums[i]);
    }}
    
}