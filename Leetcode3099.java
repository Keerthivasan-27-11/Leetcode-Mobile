
public class Leetcode3099 {
    
    public static void main(String[] args) {
        int x =18;
        int a =0;
        String str=Integer.toString(x) ;
        for(int i=0;i<str.length();i++){
            a+=Integer.parseInt(str.substring(i,i+1));
        }
        int b =a;
        if(x%a!=0){
            b=-1;
        }
        System.out.println("Hello, World!"+b);
    }
    
}