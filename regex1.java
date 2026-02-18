import java.util.regex.*;
public class regex1 {
    
    public static void main(String[] args) {
        Pattern p=Pattern.compile("d[0-9]-d[0-7]",Pattern.CASE_INSENSITIVE);
        Matcher m= p.matcher("09878-977");
        boolean b=m.matches();
        System.out.println(b);
    }
    
}