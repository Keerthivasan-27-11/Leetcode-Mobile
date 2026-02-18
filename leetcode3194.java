import java.util.*;
public class leetcode3194 {
    
    public static void main(String[] args) {
        int[] nums={1,2,3,7,8,9};
        int max=0;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-1;j++){     
                if(nums[j]>nums[j+1]){
                    int a=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=a;
                }
            }
        }
        double b=1000;
        for(int i=0;i<nums.length/2;i++){
            double min=0;
                min=nums[i]+nums[nums.length-1-i];
            min=min/2;
            if(min<b){
                b=min;
            }
        }
        System.out.println(b);
    }
    
}