
public class leetcode2683 {
    
    public static void main(String[] args) {
        int[] derived={1,0};
        int[] original=new int[derived.length];
        int a=0;
        for(int i=0;i<derived.length;i++){
            original[i]=a;
            if(i%2==0){
                a=1;
            }
            else{
                a=0;
            }
        }
        boolean b=true;
        for(int i=0;i<derived.length;i++){
            int n=(i+1)%derived.length;
            int a1=original[i]^original[n];
            if(a1!=derived[i]){
                b=false;break;
            }
        }
        System.out.println(b);
    }
    
}