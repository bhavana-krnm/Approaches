public class UnionArrays {
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int[] b={3,4,5,6};
        int[] c=new int[a.length+b.length];
        int k=0;
        for(int i=0;i<a.length;i++){
            boolean found=false;
            for(int j=0;j<k;j++){
                if(c[j]==a[i]){
                    found=true;
                    break;
                }
            }
            if(!found){
                c[k++]=a[i];
            }
        }
        for(int i=0;i<b.length;i++){
            boolean found=false;
            for(int j=0;j<k;j++){
                if(c[j]==b[i]){
                    found=true;
                    break;
                }
            }
            if(!found){
                c[k++]=b[i];
            }
        }
        for(int i=0;i<k;i++){
            System.out.print(c[i]+" ");
        }
    }
}