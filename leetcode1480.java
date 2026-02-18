
public class leetcode1480 {
    
    public static void main(String[] args) {
        int[] nums = {
            1,1,1,1,1
        };
        int[] res=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int total=0;
            for(int j=0;j<=i;j++){
                total+=nums[j];
            }
            res[i]=total;
        }
        for(int i=0;i<res.length;i++){
        System.out.println(res[i]);
    }}
    
}