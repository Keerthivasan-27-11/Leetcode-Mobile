import java.util.*;
public class leetcode1455 {
    
    public static void main(String[] args) {
        String sentence = "i am tired", searchWord = "you";
        List<String> li=new ArrayList<>();
        sentence+=sentence+" ";
        String str="";
        for(int i=0;i<sentence.length();i++){
            String st=sentence.substring(i,i+1);
            if(st.equals(" ")){
                li.add(str);
                str="";
            }else{
                str+=st;
            }
        }
        int b=0,a=0;
        for(String s:li){
            b++;
            if(s.contains(searchWord)){
                break;
            }
            else{
                a++;
            }
        }
        if(a==li.size()){
            b=-1;
        }
        if(b==0){
            b=-1;
        }
        System.out.println(b);
    }
    
}