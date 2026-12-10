public class SecondLargest {
    public static void main(String[] args) {
        int[] arr={10,50,20,80,30};
        int max=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                second=max;
                max=arr[i];
            }
            else if(arr[i]>second && arr[i]!=max){
                second=arr[i];
            }
        }
        if(second==Integer.MIN_VALUE){
            System.out.println("No Second Largest Element");
        }
        else{
            System.out.println("Second Largest: "+second);
        }
    }
}