
public class leetcode1967 {
    
    public static void main(String[] args) {
        String[] pattern={"a","abc","bc","d"};
        String word="abc";
        int count=0;
        for(int i=0;i<pattern.length;i++){
            if(word.contains(pattern[i])){
                count++;
            }
        }
        System.out.println("Hello, World!"+count);
    }
    
}