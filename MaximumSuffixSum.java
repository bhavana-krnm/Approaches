public class MaximumSuffixSum {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int sum=0;
        int max=arr[0];

        for(int i=arr.length-1;i>=0;i--){
            sum=sum+arr[i];

            if(sum>max){
                max=sum;
            }
        }

        System.out.println("Maximum Suffix Sum: "+max);
    }
}