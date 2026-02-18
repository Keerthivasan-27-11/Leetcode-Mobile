
public class leetcode21491 {
    
    public static void main(String[] args) {
        int[] nums={28,-41,22,-8,-37,46,35,-9,18,-6,19,-26,-37,-10,-9,15,14,31};
        int[] numodd=new int[nums.length/2];
        int[] numeven=new int[nums.length/2];
        int e=0,o=0;
        int[] res=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                numeven[e++]=nums[i];
            }else{
                numodd[o++]=nums[i];
            }
        }
        int count=0;
        for(int i=0;i<nums.length/2;i++){
            res[count++]=numeven[i];
            res[count++]=numodd[i];
        }
        for(int i=0;i<nums.length;i++){
        System.out.println(res[i]);}
    }
    
}