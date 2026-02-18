
public class leetcode2161 {
    
    public static void main(String[] args) {
        int[] nums={9,12,5,10,14,3,10};
        int pivot =10;
        int count=0;
        int[] res = new int[nums.length];
        for(int i= 0;i<nums.length;i++){
            for(int j=0;j<nums.length-1;j++){
            if(nums[j]>nums[j+1]){
                int a=nums[j];
                nums[j]=nums[j+1];
                nums[j+1]=a;
            }}
        }for(int i= 0;i<nums.length;i++){
            if(nums[i]>=pivot){
                res[count++]=nums[i];
            }
            else{
                res[count++]=nums[i];
            }
        }
        for(int j=0;j<res.length;j++){
        System.out.println(res[j]);
    }}
    
}