
public class leetcode7 {
    
    public static void main(String[] args) {
        long x= 1534236469;
        String res="";long a=0;
        if(x>0){
            String s=Long.toString(x);
        for(int i=s.length()-1;i>-1;i--){
            res+=s.substring(i,i+1);
        }a=Long.parseLong(res);
        }
        else{
            x=x*-1;
            String s=Long.toString(x);
        for(int i=s.length()-1;i>-1;i--){
            res+=s.substring(i,i+1);
        }a=Long.parseLong(res);
            a=a*-1;
        }
        System.out.println(a);
    }
    
}