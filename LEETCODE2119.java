
public class LEETCODE2119 {
    
    public static void main(String[] args) {
        int num =526;
        StringBuffer sb =new StringBuffer(Integer.toString(num));
        sb.reverse();
       int  num1=Integer.parseInt(sb.toString());
        System.out.println(num);
        StringBuffer sb1 =new StringBuffer(Integer.toString(num1));
        sb1.reverse();
        int res =Integer.parseInt(sb1.toString());
        System.out.println(res);
        boolean b=true;
        if(num!=res){
            b=false;
        }
        System.out.println("Hello, World!"+b);
    }
    
}