
public class leetcode2 {
    
    public static void main(String[] args) {
        int[] l1={1,2,4,4,8};
        int[] l2={2,5,3};
        String a="",b="";
        for(int i=0;i<l1.length;i++){
            a+=l1[i];
        }
         for(int j=0;j<l2.length;j++){
            b+=l2[j];
        }
        int tot=(Integer.parseInt(a)+Integer.parseInt(b));
        System.out.print(a+"  "+b+"  "+tot);
    }
    
}