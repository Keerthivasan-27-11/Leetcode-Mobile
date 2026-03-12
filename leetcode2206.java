import java.util.*;
public class leetcode2206 {
    
    public static void main(String[] args) {
        int[] nums={1,2,3,4};
        int n=nums.length/2;
                for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-1;j++){
                if(nums[j]>nums[j+1]){
                    int s=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=s;
                }
            }
        }
        boolean b=true;
        for(int i=0;i<n*2;i=i+2){
            if(nums[i]!= nums[i+1]){
                b=false;break;
            }
        }
        System.out.println(b);
    }
    
}