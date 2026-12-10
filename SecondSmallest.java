public class SecondSmallest {
    public static void main(String[] args) {
        int[] arr={10,50,20,80,30};
        int min=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                second=min;
                min=arr[i];
            }
            else if(arr[i]<second && arr[i]!=min){
                second=arr[i];
            }
        }
        if(second==Integer.MAX_VALUE){
            System.out.println("No Second Smallest Element");
        }
        else{
            System.out.println("Second Smallest: "+second);
        }
    }
}