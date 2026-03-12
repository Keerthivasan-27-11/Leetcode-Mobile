
public class leetcode2535 {
    
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        int total=0,sum=0,digit=0;String s="";
        for(int i=0;i<nums.length;i++){
            s=Integer.toString(nums[i]);
            sum+=nums[i];
            for(int j=0;j<s.length();j++){
                digit+=Integer.parseInt(s.substring(j,j+1));
        }
        }
        System.out.println(sum-digit);
    }
    
}