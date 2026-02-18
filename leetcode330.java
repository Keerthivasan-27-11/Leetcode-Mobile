
public class leetcode330 {
    
    public static void main(String[] args) {
        int[] nums={};
        int[] res=new int[nums.length];
        int min=1;
        for(int i=0;i<nums.length;i++){
            String s = Integer.toString(nums[i]);
            int total=0;
            for(int j=0;j<s.length();j++){
                total+=Integer.parseInt(s.substring(j,j+1));
            }
            res[i]=total;
        }
        for(int i=0;i<res.length;i++){
            if(i==0){
                min=res[i];
            }
            else if(min>res[i]){
                min=res[i];
            }
        }
        System.out.println(min);
    }
    
}