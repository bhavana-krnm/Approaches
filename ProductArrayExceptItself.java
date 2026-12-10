public class ProductArrayExceptItself {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int n=arr.length;
        int[] b=new int[n];
        int product;
        for(int k=0;k<n;k++){
            product=1;
            for(int i=0;i<n;i++){
                if(i!=k){
                    product=product*arr[i];
                }
            }
            b[k]=product;
        System.out.println(b[k]);
        }
    }
}
