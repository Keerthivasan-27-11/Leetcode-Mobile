
public class leetcode34611 {
    
    public static void main(String[] args) {
        String s="34789";
        boolean b=false;
        String n=s;
        for(int i=s.length();i>0;i--){
            String st="";
            for(int j=0;j<n.length()-1;j++){
                st+=(Integer.parseInt(n.substring(j,j+1))+
                Integer.parseInt(n.substring(j+1,j+2)))%10;
            }int a=0;
            if(st.length()<2){
                break;
            }
            for(int k=0;k<st.length()-1;k++){
                if(st.substring(k,k+1).equals(st.substring(k+1,k+2))){
                    a++;
                }
            }
            if(a==st.length()-1){
                b=true;
                break;
            }
            n=st;
        }
        System.out.println(b);
    }
    
}