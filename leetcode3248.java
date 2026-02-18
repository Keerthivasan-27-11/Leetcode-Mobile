
public class leetcode3248 {
    
    public static void main(String[] args) {
        int n=3;
        String[] commands={"DOWN","RIGHT","UP"};
        int[][] nums=new int[n][n];
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                nums[i][j]=count++;
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(nums[i][j]);
            }
            System.out.println();
        }
        int up=0,right=0;
        for(int i=0;i<commands.length;i++){
            if(commands[i].equals("RIGHT")){
                right++;
            }
            if(commands[i].equals("DOWN")){
                up++;
            }
            if(commands[i].equals("LEFT")){
                right--;
            }
            if(commands[i].equals("UP")){
                up--;
            }}
        System.out.println(nums[up][right]);
    }
        }
    