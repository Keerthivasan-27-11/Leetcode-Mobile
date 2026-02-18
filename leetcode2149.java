
public class leetcode2149 {
    
    public static void main(String[] args) {
        int[] nums={3,1,-2,-5,2,-4};
        int[] res=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(nums[j]>0){
                    res[i]=nums[j];
                }
            }
        }
        System.out.println("Hello, World!");
    }
    
}