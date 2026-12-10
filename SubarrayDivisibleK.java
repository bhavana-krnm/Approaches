import java.util.*;

public class SubarrayDivisibleK {
    public static void main(String[] args) {
        int[] arr={2,4,1,3};
        int k=3;
        int sum=0,count=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];

            int rem=((sum%k)+k)%k;

            if(map.containsKey(rem)){
                count+=map.get(rem);
            }

            map.put(rem,map.getOrDefault(rem,0)+1);
        }

        System.out.println("Count: "+count);
    }
}