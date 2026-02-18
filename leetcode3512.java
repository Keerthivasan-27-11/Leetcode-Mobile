
public class leetcode3512 {
    
    public static void main(String[] args) {
        int[] nums={3,9,7};
        int k=5;
        int to=0,count=0;
        for(int i=0;i<nums.length;i++){
            to+=nums[i];
        }
       /* int i=0;
        do{
            if(to%k==0){i=1;
                
            }else{
                to--;
                count++;
            }
        }while(i==1);*/
        System.out.println(count+" "+to%k);
    }
    
}