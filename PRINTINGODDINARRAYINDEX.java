
public class PRINTINGODDINARRAYINDEX {
    
    public static void main(String[] args) {
        int[] arr={10,11,12};
        int total=0;
        for(int i=0;i<arr.length;i++){
            total+=arr[i];
        }
        int j=0;
        for(int i=3;i<=arr.length;i=i+2){
            int a=i,b=0;
            do{
                int count=0;
                for(j=b;j<a;j++){
                    count+=arr[j];
                }
                total+=count;
                b++;a++;
            }while(j!=arr.length);
        }
        System.out.println(total);
    }
    
}