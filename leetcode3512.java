
public class leetcode3512 {
    
    public static void main(String[] args) {
        int[] nums={4,1,3};
        int k=4;
        int total=0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        int count=0;
        while(total%k!=0){
            total-=1;
            count++;
        }
        System.out.println(total+" "+count);
    }
    
}