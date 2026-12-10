import java.util.*;

public class CountSubarrayXOR {
    public static void main(String[] args) {
        int[] arr={4,2,2,6,4};
        int k=6;
        int xor=0,count=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<arr.length;i++){
            xor=xor^arr[i];

            if(map.containsKey(xor^k)){
                count+=map.get(xor^k);
            }

            map.put(xor,map.getOrDefault(xor,0)+1);
        }

        System.out.println("Count: "+count);
    }
}