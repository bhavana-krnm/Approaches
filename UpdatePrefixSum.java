
public class UpdatePrefixSum {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int n=arr.length;
        int[] prefix=new int[n];

        prefix[0]=arr[0];

        for(int i=1;i<n;i++) {
            prefix[i]=prefix[i-1]+arr[i];
        }

        arr[2]=10;

        prefix[0]=arr[0];

        for(int i=1;i<n;i++) {
            prefix[i]=prefix[i-1]+arr[i];
        }

        int left=1;
        int right=3;

        int sum=prefix[right];

        if(left>0) {
            sum-=prefix[left-1];
        }

        System.out.println("Range Sum: "+sum);
    }
}
