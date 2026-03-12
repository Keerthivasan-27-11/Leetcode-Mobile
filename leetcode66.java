
public class leetcode66 {
    
    public static void main(String[] args) {
        int[] digits={9,8,7,6,5,4,3,2,1,0};
        String s="";int a=0;
        for(int i=0;i<digits.length;i++){
            if(digits[i]==0){
                a++;
            }
            s+=digits[i];
        }
        long l=Integer.parseInt(s)+1;
        String rs=Long.toString(l);
        int[] res=new int[rs.length()];
        for(int i=0;i<rs.length();i++){
            res[i]=Integer.parseInt(rs.substring(i,i+1));
        }
        for(int i=0;i<rs.length();i++){
        System.out.println(res[i]);}
        System.out.println(String.format("%08l",l));
    }
    
}