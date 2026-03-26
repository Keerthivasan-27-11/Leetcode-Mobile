
public class Leetcodesample {
    
    public static void main(String[] args) {
        int n=5;
       int k=1;
        do{
            for(int i=0;i<=n;i++){
                int  a =0;
                for(int j=i;j<Math.min(n,k+i);j++){
                    System.out.print(j);
                    a=j;
                }
                System.out.println();
                if(a==n-1){
                    break;
                }
            }
            k++;
        }while(k<=n);
       /* for(int i=0;i<n;i++){
            for(int j=0;j<=n;j++){
                for(int k=j;k<i+j;k++){
                    System.out.print(k);
                }
                System.out.println();
            }
        }*/
        System.out.println("Hello, World!");
    }
    
}