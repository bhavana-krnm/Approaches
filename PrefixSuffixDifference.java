public class PrefixSuffixDifference {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int min=Integer.MAX_VALUE;
        int index=0;

        for(int i=0;i<arr.length;i++){
            int left=0,right=0;

            for(int j=0;j<i;j++){
                left+=arr[j];
            }

            for(int j=i+1;j<arr.length;j++){
                right+=arr[j];
            }

            int diff=Math.abs(left-right);

            if(diff<min){
                min=diff;
                index=i;
            }
        }

        System.out.println("Index: "+index);
        System.out.println("Minimum Difference: "+min);
    }
}