import java.util.HashSet;
import java.util.*;
public class leetcode442 {
    
    public static void main(String[] args) {
        int[] nums={4,3,2,7,8,2,3,1};
        HashSet<Integer> h= new HashSet<>();
        for(int i=0;i<nums.length;i++){
            
                h.add(nums[i]);
            }
        List<Integer> lis=new ArrayList<>();
        for(Integer i:h){
            lis.add(i);
        } 
        for(Integer i:lis){
            System.out.println(i);
        }
    }
    
}