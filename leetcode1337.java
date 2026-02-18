
public class leetcode1337 {
    
    public static void main(String[] args) {
        int[][] mat={{1,1,0,0,0},{1,1,1,1,0},{1,0,0,0,0},{1,1,0,0,0},{1,1,1,1,1}};int k = 3;
        int[] r=new int[mat.length];
        int[] r1=new int[mat.length];
        for(int i=0;i<mat.length;i++){
            int a=0;
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==1){
                    a++;
                }
            }
            r[i]=a;
            r1[i]=a;
        }
        for(int i=0;i<r.length;i++){
            for(int j=0;j<r.length-1;j++){
                if(r[j]>r[j+1]){
                    int a=r[j];
                    r[j]=r[j+1];
                    r[j+1]=a;
                }
            }
        }
        int[] n=new int [k];int s=0;
        for(int i=0;i<r.length;i++){
            for(int j=0;j<r1.length;j++){
                if(r[i]==r[j]){
                    n[s++]=j;
                    r[j]=0;
                }
            }
            if(s==k){
                break;
            }
        }
        for(int i=0;i<s;i++){
            System.out.print(n[i]);
        }
    }
    
}