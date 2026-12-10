public class MaximumProduct {
    public static void main(String[] args) {
        int[] arr={2,3,-2,4};
        int max=arr[0];
        int min=arr[0];
        int result=arr[0];

        for(int i=1;i<arr.length;i++){
            int a=arr[i];
            int b=max*arr[i];
            int c=min*arr[i];

            int tempMax=a;
            if(b>tempMax) tempMax=b;
            if(c>tempMax) tempMax=c;

            int tempMin=a;
            if(b<tempMin) tempMin=b;
            if(c<tempMin) tempMin=c;

            max=tempMax;
            min=tempMin;

            if(max>result){
                result=max;
            }
        }
        System.out.println("Maximum Product: "+result);
    }
}