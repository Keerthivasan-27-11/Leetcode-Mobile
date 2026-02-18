
public class leetcode1313 {
    
    public static void main(String[] args) {
        int[] nums={1,2,3,4};
        int[] res=new int [nums.length];
        int count=0;
        for(int i=0;i<nums.length-2;i=i+2){
            int a=nums[i+1];
            for(int j=0;j<nums[i];j++){
                res[count]=a;
                System.out.println(a+" "+nums[i]);
            }
        }
        for(int i=0;i<res.length;i++){
        System.out.println(res[i]);}
    }
    
}