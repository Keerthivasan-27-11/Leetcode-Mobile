
public class leetcode2652 {
    
    public static void main(String[] args) {
        int n=10;
        int total=0;
        for(int i=1;i<=n;i++){
            if(i%3==0 || i%5==0 || i%7==0){
                total+=i;
            }
        }
        System.out.println(total);
    }
    
}