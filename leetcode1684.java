
public class leetcode1684 {
    
    public static void main(String[] args) {
        String num1="123",num2="46";
        int count=0;
        int a=num1.length(),b=num2.length();
        String[] str=new String[((a>b)?a:b)];
        for(int i=0;i<a;i++){
            int k=Integer.parseInt(num1.substring(i,i+1));
            str[count++]=Integer.toString(k*Integer.parseInt(num2));
        }
        for(int i=0;i<str.length;i++){
        System.out.println(str[i]);}
        for(int i =0;i<str.length;i++){
            
        }
    }
    
}