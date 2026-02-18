
public class leetcode1975{
    
    public static void main(String[] args){
        int a=103;
        
        int[] l1={1,2,3};
        int[] l2={2,4,8,6};
        int[] n= new int[20];
        int count = 0;
        int max = (l1.length>l2.length)?l1.length:l2.length;
        for(int i=max;i>-1;i--){
            for(int j=max;j>-1;j--){
                int sum;
                if(i==j){
                    sum=l1[i]+l2[j];String
                    A=Integer.toString(sum);
                    String s= A.substring((A.length()-1));
                    int i2=Integer.parseInt(s);
                    n[count++] = i2;}
                    else if(i == l1.length && l2[j]!=0){
                    n[count++]=l2[i];
               }else if(j ==l2.length && l1[i]!=0){
                   n[count++]=l2[j];
               }
            }
        }
        for(int i=0;i<9;i++){
            if(n[i]==0){
                continue;
            }else{
            System.out.print(n[i]+" ");}
        }
        
    }
    
}