public class MaxMinDifference {
    public static void main(String[] args) {
        int[] arr={10,50,20,80,30};
        int max=arr[0],min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max) max=arr[i];
            if(arr[i]<min) min=arr[i];
        }
        System.out.println("Difference: "+(max-min));
    }
}