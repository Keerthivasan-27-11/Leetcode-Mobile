import java.util.Scanner;
public class Prime_Checker {
    
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter a last number to be check :");
        int a = scan.nextInt();
        for( int i=1;i<=a;i++){
            int count=0;
            for(int j=1;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==2){
            System.out.println("it is prime"+i);
        }
        else{
            System.out.println("it is not prime"+i);
        }
        }
        
    }
    
}