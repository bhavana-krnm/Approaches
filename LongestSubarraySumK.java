import java.util.*;

public class LongestSubarraySumK {
    public static void main(String[] args) {
        int[] arr={1,2,3,1,1,1,1};
        int k=3;
        int sum=0,max=0;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];

            if(sum==k){
                max=i+1;
            }

            if(map.containsKey(sum-k)){
                int length=i-map.get(sum-k);

                if(length>max){
                    max=length;
                }
            }

            map.putIfAbsent(sum,i);
        }

        System.out.println("Longest Length: "+max);
    }
}