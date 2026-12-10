public class Equilibrium {
    public static void main(String[] args) {
        int[] a={1,3,5,2,2};
        int n=a.length;
        int ts=0;
        for(int num:a){
            ts=ts+num;
        }
        int ls=0;
        for(int i=0;i<a.length;i++){
            int rs=ts-ls-a[i];
            if (ls==rs) {
                System.out.println(i);
                return;
            }
            ls=ls+a[i];
        }
        System.out.println("No equilibrium index");
    }
}
