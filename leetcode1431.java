import java.util.*;
public class leetcode1431 {
    
    public static void main(String[] args) {
        int[] candies = {12,1,12};int  extraCandies = 10;
        List<Boolean> b=new ArrayList<>();
        int[] re=candies;int count=0;
        for(int i=0;i<candies.length;i++){
            int j=0;
            boolean b1=true;
            do{
                if(re[j]>candies[i]+extraCandies){
                    b1=false;
                }
                j++;
            }while(re.length!=j);
            b.add(b1);
        }
        System.out.println(b);
    }
    
}