import java.util.*;
public class leetcode2206 {
    
    public static void main(String[] args) {
        int[] nums={9,4,18,3,2,6,18,15,7,15,6,4,15,14,7,4,15,4,3,17,9,13,13,12,2,14,12,17};
        int n=nums.length/2;
        int count=0;
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<i;j++){
                if(i==j){
                    continue;
                }
                else if(nums[i]==nums[j]){
                    count++;
                    res.add(nums[i]+nums[j]);
                    nums[j]=0;
                }
            }
        }
        boolean b=true;
        if(count==n){
            b=true;
        }
        else{
            b=false;
        }
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
        }
        System.out.println(res.size()+" "+nums.length);
    }
    
}