import java.util.*;
public class leetcode1408 {
    
    public static void main(String[] args) {
        String[] words = {"mass","as","hero","superhero"};
        int count=0;
        List<String> li=new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
    for (int j = 0; j < words.length; j++) {
        if(j==i){
            continue;
        }
        if(words[i].contains(words[j])){
            li.add(words[j]);
        }
    }}
        for(String i:li){
        System.out.println(i);}
    }
    
}