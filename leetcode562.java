import java.lang.*;
public class leetcode562 {
    
    public static void main(String[] args) {
        int[] nums={6,2,6,5,1,2};
        int total=0;
        for(int i= 0;i<nums.length;i++){
            for(int j=0;j<nums.length-1;j++){
            if(nums[j]>nums[j+1]){
                int a=nums[j];
                nums[j]=nums[j+1];
                nums[j+1]=a;
            }}}
        for(int i=0;i<nums.length/2;i++){
            total+=Math.min(nums[i],nums[i+2]);
        }
        System.out.println(total);
    }
    
}