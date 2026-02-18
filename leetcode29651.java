import java.util.*;
public class leetcode29651 {
    
    public static void main(String[] args) {
        int[][] grid={{1,3},{2,2}};
        int a = grid.length*grid.length;
        int[] an=new int[a];
        HashSet<Integer> lis=new HashSet<>();
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid.length;j++){
                an[count++]=grid[i][j];
            }
        }
        for(int i=0;i<a;i++){
            int n=0;
            for(int j=0;j<a;j++){
                if(an[i]==an[j]){
                n++;
            }}
            if(n>2){
                
            }else{
                lis.add(an[i]);
            }
        }
        for(int i=1;i<=a;i++){
            int n=0;
            for(int j=0;j<a;j++){
                if(an[j]==i){
                    n++;
                }
            }
            if(n>=1){
                
            }
            else{
                lis.add(i);
            }
        }
        for(Integer i:lis){
        System.out.println(i);}
    }
    
}