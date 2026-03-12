
public class leetcode762 {
    
    public static void main(String[] args) {
        int left=6,rigth=10;
        String[] str=new String[(rigth-left)+1];
        int a=0;
        for(int i=0;i<=rigth;i++){
            str[a++]=Integer.toBinaryString(i);
        }
        int count=0;
        int[] n={1,2,3,5,7,11,13,17,19,23,31,29};
        for(int i=0;i<str.length;i++){
            int b=0;
            for(int j=0;j<str[i].length();j++){
                if(str[i].substring(j,j+1).equals("1")){
                    b++;
                }
            }
            for(int k=0;k<n.length;k++){
                if(n[i]==b){
                    count++;
                    break;
                }
            }
        }
        System.out.println(count);
    }
    
}