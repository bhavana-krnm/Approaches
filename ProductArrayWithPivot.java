
public class ProductArrayWithPivot {
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int n=a.length;
        int[] b=new int[n];

        for(int k=0;k<n;k++) {
            int product=1;

            for(int i=0;i<n;i++) {
                if(i!=k) {
                    product=product*a[i];
                }
            }

            b[k]=product;
            System.out.println(b[k]);
        }
    }
}
