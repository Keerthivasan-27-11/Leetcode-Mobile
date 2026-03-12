
public class leetcode451 {
    
    public static void main(String[] args) {
        String s="tree";
        int[] st=new int[s.length()];
        for(int i=0;i<st.length;i++){
            for(char ch='a';ch<='z';++ch){
                int a=1;a++;
                if(s.substring(i,i+1).equals(Character.toString(ch))){
                    st[i]=a;break;
                }
                System.out.println(a);
            }
        }
        for(int i= 0; i<s.length();i++){
            for(int j=0;j<s.length()-1;j++){
                if(st[j]>st[j+1]){
                    int n=st[j];
                    st[j]=st[j+1];
                    st[j+1]=n;
                }
            }
        }
        for(int i= 0; i<s.length();i++){
        System.out.println(st[i]);
    }}
    
}