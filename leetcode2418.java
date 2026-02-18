
public class leetcode2418 {
    
    public static void main(String[] args) {
        String[] names={"GXLVEHVABFOGSFXUYYR","TUHxnsxmu","X","OOYBLVKmzlaeaxbprc","ARNLAPtfvmutkfsa","XPMKPDUWOQEEILtbdjip","QICEutjbr","R"};
        int[] heights={11578,89340,73785,12096,55734,89484,59775,72652};
        int[] res=new int[names.length];
        for(int i=0;i<heights.length;i++){
            res[i]=heights[i];
        }
       String[] res1=new String[names.length];
    for(int i=0;i<names.length;i++){
            for(int j=0;j<names.length-1;j++){
                if(heights[j]<heights[j+1]){
                    int s=heights[j];
                    heights[j]=heights[j+1];
                    heights[j+1]=s;
                }
            }
        }
        for(int i=0;i<res.length;i++){
            for(int j=0;j<res.length;j++){
                if(heights[i]==res[j]){
                    res1[i]=names[j];
                }
            }
        }
        for(int i=0;i<names.length;i++){
        System.out.println(res1[i]);
        System.out.println(heights[i]);
    }}
    
}