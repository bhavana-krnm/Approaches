class RangeSum{
    public static void main(String[] args) {
        int[] a={2,4,6,8,10};
        int n=a.length;
        int[] b=new int[n];
        b[0]=a[0];
        for(int i=1;i<n;i++){
            b[i]=b[i-1]+a[i];
        }
        int l=0;
        int r=3;
        int sum;
        if(l==0){
            sum=b[r];
        }
        else{
            sum=b[r]-b[l-1];
        }
        System.out.println(sum);
    }
}
/* 
        int sum=0;
        for(int i=1;i<=3;i++){
            sum=sum+a[i];
        }
        System.out.println("Prefix Sum = "+sum);
     */