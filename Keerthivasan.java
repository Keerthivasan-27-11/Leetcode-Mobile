
public class Keerthivasan {
    
    public static void main(String[] args) {
        /*String s="000000111010101100000110011001101000001011100100111001001101110110111011101111010011000011010000001100011100010010001101111010011000111000011111111111011001000100000111101110010101001010111011011110110000011111001000100111001111000000110100100100010000111111101010110111011100010010110101100100011100001000100011111000111101111101110100111001101011101010000110000011111101001111011011000000100001110100110010000011010101111101010110110011100010100010101000011110110011111010110011111111101000000110100101110001010101101110100010100000110011011100000110110001101111111000101111110101000101100110100111100011000110111010111111011101010010000111101100111001001111001";int k=19;
        int count=0;boolean b1=false;
        for(int i=0;i<Math.pow(2,k);i++){
            String st=Integer.toBinaryString(i);
            if(st.length()<k){
                for(int j=0;j<(k-st.length());j++){
                    st="0"+st;
                }
            }
            if(s.contains(st)){
                count++;
            }
        }
        if(count == Math.pow(2,k)){
            b1=true;
        }
       
        System.out.println(b1); */
       // System.out.println(String.format("%4s",Integer.toBinaryString(1)).replace(' ','0'));
        int[] arr={1,1,1,1,1};
        int count = 0;
        int a =0,b=0,c=0;
		for(int k =0;k<arr.length;k++) {
			for(int j = 0;j<=k;j++) {
				for(int i = 0;i<j;i++) {
					a=a^arr[i];
					b=b^arr[j];
					if(a==b) {
					    System.out.println(a+" "+b);
						count++;
					    a=0;b=0;
				    }
				}
			}
		}
        System.out.println(count);
    }
    
}