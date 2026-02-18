
public class leetcode709 {
    
    public static void main(String[] args) {
        String s="Hello";
        String res="";
        for(int i=0;i<s.length();i++){
            String a = s.substring(i,i+1);
            if(a.equals(a.toLowerCase())){
                res+=a;
            }
            else{
                res+=a.toLowerCase();
            }
        }
        System.out.println(res);
    }
    
}