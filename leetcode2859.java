
public class leetcode2859 {
    
    public static void main(String[] args) {
        int[] nums={4,3,2,1};
        int k=2;
        int total=0;
        for(int i=0;i<nums.length;i++){
            int a=0;
            String str=Integer.toBinaryString(i);
            for(int j=0;j<str.length();j++){
                if(str.substring(j,j+1).equals("1")){
                    a++;
                }
            }
            if(a==k){
                total+=nums[i];
            }
        }
        System.out.println(total);
    }
    
}