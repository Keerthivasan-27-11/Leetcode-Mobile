
public class leetcode1844 {
    
    public static void main(String[] args) {
        String s="a1b2c3d4e";
        String[] c={"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
        String res="";
        for(int i=0;i<s.length()-1;i=i+2){
            String st = s.substring(i,i+1);
            int a = Integer.parseInt(s.substring(i+1,i+2));
            for(int j=0;j<26;j++){
                if(st.equals(c[j])){
                    res+=st+c[j+a];
                }
            }
        }
        if(s.length()%2!=0){
            res+=s.substring(s.length()-1,s.length());
        }
        System.out.println(res);
    }
    
}