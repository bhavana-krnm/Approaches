public class LeftRightSum {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};

        for(int i=0;i<arr.length;i++){
            int left=0,right=0;

            for(int j=0;j<i;j++){
                left=left+arr[j];
            }

            for(int j=i+1;j<arr.length;j++){
                right=right+arr[j];
            }

            System.out.println("Index "+i+": Left Sum = "+left+", Right Sum = "+right);
        }
    }
}