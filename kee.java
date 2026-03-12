
public class kee {
    
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5};
        String st="";
        for(int i=0;i<nums.length;i++){
            st+=nums[i];
        }
        for(int i=0;i<st.length()-3;i=i+2){
            for(int j=i;i<i+2;j=j+2){
                System.out.print(st.substring(j));
            }
            System.out.println();
        }
        System.out.println(st);
    }
    
}