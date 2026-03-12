
public class leetcode1720 {
    
    public static void main(String[] args) {
        int[] encoded = {6,2,7,3};int first = 4;
        int[] re=new int[encoded.length+1];
        int c=0,a=0,b=0;
        re[c++]=first;
        do{
            for(int i=0;i<Math.pow(10,5);i++){
                if((re[a]^i) == encoded[c-1]){
                    re[c++]=i;
                    break;
                }
            }
            a++;
        }while(a!=encoded.length);
        for(int i=0;i<re.length;i++){
        System.out.println(re[i]);}
    }
    
}