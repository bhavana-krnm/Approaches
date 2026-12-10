public class RearrangeByIndex {
    public static void main(String[] args) {
        int[] arr={2,0,3,1};
        int[] result=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            result[arr[i]]=i;
        }
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
    }
}