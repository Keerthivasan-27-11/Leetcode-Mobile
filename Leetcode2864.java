
public class Leetcode2864 {
    
    public static void main(String[] args) {
        String s="0101";
        int max =0;
        int n=(int)Math.pow(2,s.length());
        for(int i=1;i<=n;i++){
            if(i%2!=0){
                max = Math.max(max,i);
            }
        }
        for(int i=n;i>=1;i--){
            if(i%2!=0){
                max =Math.max(max, i);
            }
        }
        System.out.println(Integer.toBinaryString(max)+max);
    }
    
}