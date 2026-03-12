import java.util.*;
public class leetcode1561 {
    
    public static void main(String[] args) {
        int[] piles={2,4,1,2,7,8};
        int max=0;
        HashSet<Integer> li=new HashSet<>();
        for(int i=0;i<piles.length-3;i++){
            int a=0,b=0,c=0,d=0;
            for(int j=i;j<i+3;j++){
               li.add(piles[j]);
            }
            List<Integer> l=new ArrayList<>(li);
           if(max<(l.get(0+i)+l.get(1+i))){
                max=l.get(0+i)+l.get(1+i);
            }
        }
        System.out.println(max);
    /*HashSet<Integer> hashSet = new HashSet<>();
hashSet.add(10);
hashSet.add(20);
hashSet.add(30);

// Convert to ArrayList to access by index
ArrayList<Integer> list = new ArrayList<>(hashSet);
int sum = list.get(0) + list.get(1);
System.out.println("Sum: " + sum);*/
    }
    
}