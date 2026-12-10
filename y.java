public class EqualSumParts {
    public static void main(String[] args) {
        int[] arr={1,2,3,0};
        int total=0;
        int left=0;
        boolean found=false;

        for(int i=0;i<arr.length;i++){
            total+=arr[i];
        }

        for(int i=0;i<arr.length-1;i++){
            left+=arr[i];

            if(left==total-left){
                found=true;
                break;
            }
        }

        if(found){
            System.out.println("Can be divided into equal sum parts");
        }
        else{
            System.out.println("Cannot be divided into equal sum parts");
        }
    }
}