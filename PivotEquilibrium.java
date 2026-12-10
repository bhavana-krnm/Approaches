public class PivotEquilibrium {
    public static void main(String[] args) {
        int[] a={1,3,5,2,2};
        int n=a.length;
        int pivot=-1;
        for(int k=1;k<=n-2;k++){
            int ls=0,rs=0;
            pivot=k;
            for(int i=0;i<n;i++){
                if(i<pivot){
                    ls=ls+a[i];
                }
                else if(i>pivot){
                    rs=rs+a[i];
                }
            }
            if(rs==ls){
                System.out.println("Index = "+pivot);
            }
        }
    }
}
