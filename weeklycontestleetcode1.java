
public class weeklycontestleetcode1 {
    
    public static void main(String[] args) {
        String s="idea";
        String re="";
        String[] ch={"a","e","i","o","u"};
        for(int i=0;i<s.length()-1;i++){
            int j=0,count=0;
            for(j=i;j<5;j++){
                for(int k=0;k<j;k++){
                if(s.substring(j,j+1).equals(ch[k])){
                    
                }
            }
        }
        System.out.println(re);
    }
    
}