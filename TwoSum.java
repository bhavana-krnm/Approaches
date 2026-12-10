import java.util.*;
public class TwoSum {
    public static void main(String[] args) {
        int[] arr={2,7,11,15};
        int k=9;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int required=k-arr[i];
            if(map.containsKey(required)){
                System.out.println("Pair: "+required+" "+arr[i]);
                return;
            }
            map.put(arr[i],i);
        }
        System.out.println("No Pair Found");
    }
}