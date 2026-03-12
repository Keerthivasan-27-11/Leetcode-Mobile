
public class leetcode33 {
    
    public static void main(String[] args) {
        int[] nums={4,5,6,7,0,1,2};
        int[] res=new int[nums.length];
        int n=nums.length/2;
        int a=0;
        for(int i=n;i<nums.length;i++){
            res[a++]=nums[i];
        }
        for(int i=0;i<n;i++){
            res[a++]=nums[i];
        }
        System.out.println();
    }
    
}