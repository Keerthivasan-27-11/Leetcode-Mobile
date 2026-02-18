import java.util.*;

public class Leetcode206 {
    
    public static void main(String[] args) {
        LinkedList<Integer> head=new LinkedList<>();
        head.add(1);
        head.add(2);
        head.add(3);
        head.add(4);
        head.add(5);
        int[] res=new int[head.size()];
        int count=0;
        for(Integer i:head){
            res[count++]=i;
        }
        int[] res1=new int[head.size()];
        for(int i=0;i<res.length;i++){
            res1[Math.abs(((res.length-1)-i))]=res[i];
        }
        LinkedList<Integer> head1=new LinkedList<>();
        for(int i = 0; i<res1.length; i++){
            head1.add(res1[i]);
        }
    }
    
}