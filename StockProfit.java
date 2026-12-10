public class StockProfit {
    public static void main(String[] args) {
        int[] arr={7,2,5,1,8,3,9};
        int min=arr[0],profit=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]-min>profit){
                profit=arr[i]-min;
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Maximum Profit: "+profit);
    }
}