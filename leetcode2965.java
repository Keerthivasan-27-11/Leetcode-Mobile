import java.util.*;
import java.lang.*;
public class leetcode2965 {
    
    public static void main(String[] args) {
        int[][] grid={{1,3},{2,2}};
        int len=grid.length*grid.length;
        int[] res=new int[len];
        int count=0;
        HashSet<Integer> lis=new HashSet<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid.length;j++){
                  res[count++]=grid[i][j];
            }
        }
            
    for(int i=0;i<res.length;i++){
        int a=0;
        
    }
       for(int i=1;i<=res.length;i++){
         for(int j=0;j<res.length;j++){
            if(res[j]==i){
                
            }
            else{
                
            }
        }}
        for(Integer i:lis){
            System.out.println(i);
        }
    }
    
}
