import java.util.*;
public class leetcode2325 {
    
    public static void main(String[] args) {
        String key = "the quick brown fox jumps over the lazy dog", message = "vkbs bs t suepuv";
        String s[] = new String[26];int count=0;
        List<String> lis=new ArrayList<>();
        String[] st= new String[key.length()];
        for(int i=0;i<key.length();i++){
            if(key.substring(i,i+1).equals(" ")){
                continue;
            }
            else{
                st[count++]=key.substring(i,i+1);
                ;}
        }
        String a[]=new  String[26];int an=0;
        for(char ch='a';ch<='z';++ch){
            a[an++]=Character.toString(ch);
        }
        String r="";
        for(int i=0;i<message.length();i++){
            String res=message.substring(i,i+1);int c=0;
            for(int j=0;j<st.length;j++){
                if(res.equals(st[j])){
                    r+=a[j%26];
                }
            }
        }
        System.out.println(r);
    }
    
}