
public class leetcode3550 {
    
    public static void main(String[] args) {
        int[] nums={1,10,11};
        int n =0,b=0;
        for(int i=0;i<nums.length;i++){
            String str =Integer.toString(nums[i]);
            int a = 0;
            for(int j=0;j<str.length();j++){
                a+=Integer.parseInt(str.substring(j,j+1));
            }
            System.out.println(a);
            if(a == i){
                n=i;
                b++;
                break;
            }
        }
        if(n==0&&b==0){
            n=-1;
        }
        System.out.println("Hello, World!"+n);
    }
    
}