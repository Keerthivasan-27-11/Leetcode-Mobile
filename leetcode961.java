
public class leetcode961 {
    
    public static void main(String[] args) {
        int[] nums={2,1,2,5,3,2};
        int min=0,b=0;
        for(int i=0;i<nums.length;i++){
            int a=0;
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    a++;
                }
            }if(min<a){
                min=a;
                b=nums[i];
            }
        }
        System.out.println(b);
    }
    
}