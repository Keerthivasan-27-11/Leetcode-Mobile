
public class leetcode3688 {
    
    public static void main(String[] args) {
        int[] nums={7,9,11};
        int total=0;
        int a=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                a++;
            }
        }
        if(a>=1){
            for(int i=0;i<nums.length;i++){
                if(nums[i]%2==0){
                    total|=nums[i];
                }
            }
        }
        System.out.println(total);
    }
    
}