public class RearrangePositiveNegative {
    public static void main(String[] args) {
        int[] arr={1,2,-3,-4,5,-6};
        int[] positive=new int[arr.length];
        int[] negative=new int[arr.length];
        int p=0,n=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=0) positive[p++]=arr[i];
            else negative[n++]=arr[i];
        }
        int i=0,j=0,k=0;
        while(i<p && j<n){
            arr[k++]=positive[i++];
            arr[k++]=negative[j++];
        }
        while(i<p) arr[k++]=positive[i++];
        while(j<n) arr[k++]=negative[j++];
        for(int x=0;x<arr.length;x++){
            System.out.print(arr[x]+" ");
        }
    }
}