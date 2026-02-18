
public class leetcode1545 {
    
    public static void main(String[] args) {
        String s1="0",s2="011",s3="0111001",s4="0111001100110001";
        
        int n=5,k=16;
        char c='0';
        if(n==1){
            c=s1.charAt(k-1);
        }
        if(n==2){
            c=s2.charAt(k-1);
        }if(n==3){
            c=s3.charAt(k-1);
        }
        if(n>=4){
            c=s4.charAt(k-1);
        }
        System.out.println(c);
    }
    
}