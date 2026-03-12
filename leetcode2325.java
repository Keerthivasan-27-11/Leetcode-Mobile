
public class leetcode2325 {
    
    public static void main(String[] args) {
        String key = "the quick brown fox jumps over the lazy dog", message = "vkbs bs t suepuv";
        String[] st=new String[key.length()];int c=0;
        for(int i=0;i<key.length();i++){
            if(key.substring(i,i+1).equals((" "))){
                
            }else{
             st[c++]=key.substring(i,i+1);}
        }
        String[] ch=new String[26];int a=0;
        for(char c1='a';c1<='z';++c1){
            ch[a++]=Character.toString(c1);
        }
        String str="";
        for(int i=0;i<message.length();i++){
            if(message.substring(i,i+1).equals(" ")){
                str+=" ";
            }
            int j=0;
            do{
                j++;
                
            }while(message.substring(j,j+1))
        }
    }
    
}