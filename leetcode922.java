
public class leetcode922 {
    
    public static void main(String[] args) {
        int[] nums={2,3};
        int[] od=new int[nums.length/2];
        int[] ev=new int[nums.length/2];
        int e=0,o=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                ev[e++]=nums[i];
            }
            else{
                od[o++]=nums[i];
            }
        }
        int[] res=new int[nums.length];
        int count =0;
        for(int i=0;i<ev.length;i++){
            res[count++]=ev[i];
            res[count++]=od[i];
        }
        for(int i=0;i<res.length;i++){
        System.out.println(res[i]);}
    }
    
}