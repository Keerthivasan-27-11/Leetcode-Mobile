
public class leetcode1281 {
    
    public static void main(String[] args) {
        int n=234;
        String res = Integer.toString(n);
        int por=1,sum=0;
        for(int i=0;i<res.length();i++){
            por*=Integer.parseInt(res.substring(i,i+1));
            sum+=Integer.parseInt(res.substring(i,i+1));
        }
        System.out.println(por+" "+sum);
    }
    
}