
public class Leetcode1716 {
    
    public static void main(String[] args) {
        int n=20;
        int total=0;
        for(int i=1;i<=n;i++){
            System.out.println(i%7);
            if(i%7==0){
                total+=b+7;
                b++;
            }else{
                total+=b+(i%7);
            }
        }
        System.out.println("Hello, World!"+total);
    }
    
}