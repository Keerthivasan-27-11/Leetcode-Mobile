
public class leetcode3042 {
    
    public static void main(String[] args) {
        String[] words = {"a","aba","ababa","aa"};
int count = 0;

for (int i = 0; i < words.length; i++) {
    for (int j = i; j < words.length; j++) {

        int n = words[i].length();
        int n1 = words[j].length();
        if(i==j){
            continue;
        }
        if (n > n1) {
            continue;
        }

        if (words[i].equals(words[j].substring(0, n)) &&
            words[i].equals(words[j].substring(n1 - n, n1))) {
            count++;
        }
    }
}

System.out.println(count);
        System.out.println(count);
    }
}