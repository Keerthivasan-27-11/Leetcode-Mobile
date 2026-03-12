
public class leetcode2433 {
    
    public static void main(String[] args) {
        int[] pref = {580749,257475,683852,498321,554252,183734,902737,233091};
        int[] re=new int[pref.length];
        int c=0,a=0;
        for(int i=0;i<pref.length;i++){
            int b=0;
            do{
                b++;
            }while((a^b)!=pref[i]);
            re[c++]=b;a^=re[i];
        } 
        for(int i=0;i<re.length;i++){
        System.out.println(re[i]);}
    }
    
}