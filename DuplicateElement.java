public class DuplicateElement {
    public static void main(String[] args) {
        int[] arr={1,2,3,2,4,3,5};
        for(int i=0;i<arr.length;i++){
            boolean found=false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    found=true;
                    break;
                }
            }
            if(found){
                boolean printed=false;
                for(int k=0;k<i;k++){
                    if(arr[i]==arr[k]){
                        printed=true;
                        break;
                    }
                }
                if(!printed){
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }
}