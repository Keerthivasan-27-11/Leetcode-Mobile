
public class stringformatt {
    
    public static void main(String[] args) {
        int n =3;
        String s=Integer.toBinaryString(n);
        System.out.println(s);
        for(int i=0;i<n-s.length();i++){
            s="0"+s;
        }
        System.out.println(s);
    }
}