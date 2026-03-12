
public class leetcode190 {
    
    public static void main(String[] args) {
        int n=2147483644;
        String s=Integer.toBinaryString(n);
        String res="";int total=0;
        if(s.length()<32){
            for(int i=s.length();i<32;i++){
            s="0"+s;}
        }
        int a=0;
        for(int i=s.length()-1;i>-1;i--){
            res+=s.substring(i,i+1);}
        for(int i=res.length()-1;i>-1;i--){
            total+=Integer.parseInt(res.substring(i,i+1))*Math.pow(2,a++);
        }
        System.out.println();
        System.out.println(res.length());
        System.out.println(total);
    }
    
}