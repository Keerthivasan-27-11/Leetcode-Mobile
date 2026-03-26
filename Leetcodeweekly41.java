
public class Leetcodeweekly41 {
    
    public static void main(String[] args) {
        int[] nums1={30,99,80};
        int[] nums2=new int[nums1.length];
        int e=0,o=0,a=0;
        for(int i=0;i<nums1.length;i++){
            if(nums1[i]%2==0){
                        e++;
                    }else{
                        o++;
                    }
        }
       boolean b=false;
        if((o==0 && e==nums1.length) || (o==nums1.length && e==0)){
            b=true;
        }else{
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums1.length;j++){
                if(i!=j){
                    nums2[i]=nums1[i]-nums1[j];
                    //break;
                }
                else{
                    nums2[i]=nums1[i];//break;
                }
            }
        }
        }
        e=o=0;
        for(int i=0;i<nums1.length;i++){
            if(nums2[i]%2==0){
                        e++;//System.out.println(1);
                    }else{
                        o++;
                    }
        }
        if((o==0 && e==nums2.length) || (o==nums2.length && e==0)){
            b=true;
        }
        System.out.println("Hello, World!"+b+e+o);
        for(int i=0;i<nums2.length;i++){
            System.out.println(nums2[i]);
        }
    }
    
}