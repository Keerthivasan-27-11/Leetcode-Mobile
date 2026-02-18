
public class leetcode2744 {
    
    public static void main(String[] args) {
        String[] words={"aa","ab"};
        int count=0;
        for(int i=0;i<words.length;i++){
            String re ="";
            for(int j=words[i].length()-1;j>=0;j--){
                re+=words[i].substring(j,j+1);
            }
            for(int k=0;k<words.length;k++){
                if(i==k){
                    continue;
                }
                if(words[k].equals(re)){
                    count++;
                }
            }
        }
        System.out.println(count/2);
    }
    
}