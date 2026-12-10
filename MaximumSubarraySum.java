public class MaximumSubarraySum {
    public static void main(String[] args) {
        int[] arr={-2,1,-3,4,-1,2,1,-5,4};
        int sum=arr[0];
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(sum+arr[i]>arr[i]){
                sum=sum+arr[i];
            }
            else{
                sum=arr[i];
            }
            if(sum>max){
                max=sum;
            }
        }
        System.out.println("Maximum Subarray Sum: "+max);
    }
}