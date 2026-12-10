public class MinimumDifferencePair {
    public static void main(String[] args) {
        int[] arr={8,1,5,12,3};
        int minDiff=Integer.MAX_VALUE;
        int first=0,second=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                int diff=arr[i]-arr[j];
                if(diff<0) diff=-diff;
                if(diff<minDiff){
                    minDiff=diff;
                    first=arr[i];
                    second=arr[j];
                }
            }
        }
        System.out.println("Pair: "+first+" "+second);
        System.out.println("Minimum Difference: "+minDiff);
    }
}