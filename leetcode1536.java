
public class leetcode1536 {
    
    public static void main(String[] args) {
        int[][]  grid= {{1,0,0,0},{1,1,1,1},{1,0,0,0},{1,0,0,0}};
        int count=0;
        int b=0;
        for(int i=0;i<grid.length;i++){
            if(grid[i][i]==1){
                b++;
            }
        }
        if(b==grid.length){
            count=0;
        }else{
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid.length;j++){
                if(grid[j][j]!=1){
                    for(int k=0;k<grid.length-1;k++)
                    { if(grid[j][j]!=1){
                            int[] a=grid[k];
                            grid[k]=grid[k+1];
                            grid[k+1]=a;}
                        else{
                            count++;
                            break;
                        }
                    }
                }
            }
        }}
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid.length;j++){
        System.out.print(grid[i][j]);
            }System.out.println();
        }
        if(count==0){
            count=-1;
        }System.out.println(count);
    }
    
}