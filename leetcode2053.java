
public class leetcode2053 {
    
    public static void main(String[] args) {
        String[] arr={"aaa","aa","a"};
        int k=1;String res="";int a =0;
        for(int i=0;i<arr.length;i++){
            int a1=0;
            for(int j=0;j<arr.length;j++)
            {
                if(arr[i].equals(arr[j])){
                    a1++;
                }
            }
            if(a1==1){
                a++;
            }
            if(a1==1){
                if(a==k){
                res=arr[i];}}
            if(a==k){
                break;
            }
        }
        System.out.println(res);
    }
    
}