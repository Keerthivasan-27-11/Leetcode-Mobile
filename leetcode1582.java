
public class leetcode1582 {
    
    public static void main(String[] args) {
        int[][] mat={{1,0,0},{0,1,0},{0,0,1}};
        int c=0;
        for(int i=0;i<mat.length;i++){
            int co=0;
            for(int j=0;j<mat[i].length;j++){
                int co1=0;
                if(mat[i][j]==1){
                for(int k=0;k<mat.length;k++){
                if(mat[k][j]==1){
                    co++;
                }
            }}
            }
            c++;
            if(co==1){
                count++;
            }
        }
        System.out.print(count);
    }
    
}