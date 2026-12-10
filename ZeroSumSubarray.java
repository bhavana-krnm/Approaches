import java.util.*;

public class ZeroSumSubarray {
    public static void main(String[] args) {
        int[] arr={4,2,-3,1,6};
        int sum=0;
        boolean found=false;

        HashSet<Integer> set=new HashSet<>();
        set.add(0);

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];

            if(set.contains(sum)){
                found=true;
                break;
            }

            set.add(sum);
        }

        if(found){
            System.out.println("Zero Sum Subarray Found");
        }
        else{
            System.out.println("Zero Sum Subarray Not Found");
        }
    }
}