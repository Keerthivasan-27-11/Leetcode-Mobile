
public class leetcode2185 {
    
    public static void main(String[] args) {
        String[] words={"leetcode","win","loops","success"};
        String pref="code";
        int count=0;
        for(int i=0;i<words.length;i++){
            String res="";
            if(words[i].length()>=pref.length()){
            for(int j=0;j<pref.length();j++){
                res+=words[i].substring(j,j+1);
            }
            System.out.println(res);
            if(pref.equals(res)){
                count++;
            }}
        }
        System.out.println(count);
    }
    
}