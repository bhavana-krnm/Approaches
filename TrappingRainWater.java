public class TrappingRainWater {
    public static void main(String[] args) {
        int[] arr={3,0,2,0,4};
        int water=0;

        for(int i=1;i<arr.length-1;i++){
            int left=arr[i];
            int right=arr[i];

            for(int j=0;j<i;j++){
                if(arr[j]>left){
                    left=arr[j];
                }
            }

            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>right){
                    right=arr[j];
                }
            }

            int min=left;
            if(right<min){
                min=right;
            }

            water+=min-arr[i];
        }

        System.out.println("Trapped Water: "+water);
    }
}