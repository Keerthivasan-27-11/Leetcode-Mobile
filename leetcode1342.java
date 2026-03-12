
public interface leetcode1342 {
    public static void main(String[] args){
        int num=14;
        int co=0;
        while(num!=0){
            co++;
            if(num%2==0){
                num/=2;
            }else{
                num-=1;
            }
        }
        System.out.println(co);
    }
}