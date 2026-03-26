
public class Leetcode2769 {
    
    public static void main(String[] args) {
        int num=4,t=1;
        int num1=num,t1=t;
        int max =0;
        int x =num+t+1;
        int x1=x;
        for(int i=0;i<t;i++){
            x+=1;
            num-=1;
            max=Math.max(num,(x));
        }
      /*  for(int i=0;i<t;i++){
            x1+=1;
            num1-=1;
            max=Math.max(max,(x1+num1));
        }*/
        System.out.println(max);
    }
    
}