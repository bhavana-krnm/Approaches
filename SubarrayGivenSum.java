public class SubarrayGivenSum {
    public static void main(String[] args) {
        int[] arr={1,2,3,7,5};
        int k=12;
        int sum=0,start=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            while(sum>k){
                sum-=arr[start];
                start++;
            }
            if(sum==k){
                System.out.println("Subarray found from index "+start+" to "+i);
                return;
            }
        }
        System.out.println("Subarray Not Found");
    }
}