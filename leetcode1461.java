import java.util.regex.*;
public class leetcode1461 {
    
    public static void main(String[] args) {
        String s="00000000001011100";int k=3;
        int count=0;boolean b1=false;
        for(int i=0;i<k*k;i++){
            String st=Integer.toBinaryString(i);
            if(st.length()<=k){
                for(int l=0;l<(k-st.length());l++){
                    st="0"+st;
                }
            }
            Pattern p=Pattern.compile(st);
            Matcher m=p.matcher(s);
            boolean b=false;
            while(m.find()){
                b=true;
                System.out.println(st);
                break;
            }
            if(b==true){
                count++;
            }
        }
        if(count == Math.pow(2,k)){
            b1=true;
        }
        System.out.print(b1+""+(Math.pow(2,k)==count));
    }}