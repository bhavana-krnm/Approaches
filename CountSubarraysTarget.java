import java.util.*;

public class CountSubarraysTarget {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int target=5;
        int sum=0,count=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];

            if(map.containsKey(sum-target)){
                count+=map.get(sum-target);
            }

            map.put(sum,map.getOrDefault(sum,0)+1);
        }

        System.out.println("Count: "+count);
    }
}