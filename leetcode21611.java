
public class leetcode21611 {
    
    public static void main(String[] args) {
        int[] nums={9,12,5,10,14,3,10};
        int pivot =10;
        int count=0;
        int[] res = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot){
                res[count++]=nums[i];
                nums[i]=0;
            }
        }for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                continue;
            }else{
                res[count++]=nums[i];
            }
        }
        for(int i=0;i<res.length;i++){
        System.out.println(res[i]);}
    }
    
}