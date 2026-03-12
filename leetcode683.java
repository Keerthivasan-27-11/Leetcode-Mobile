
public class leetcode683 {
    
    public static void main(String[] args) {
        int n=11;
        String s=Integer.toBinaryString(n);
        boolean b=true;
        for(int i=0;i<s.length()-1;i++){
            if(s.substring(i,i+1).equals(s.substring(i+1,i+2))){
                b=false;break;
            }
        }
        System.out.println(b);
    }
    
}