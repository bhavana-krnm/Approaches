public class LongestConsecutive {
    public static void main(String[] args) {
        int[] arr={100,4,200,1,3,2};
        int max=0;
        for(int i=0;i<arr.length;i++){
            int count=1;
            int num=arr[i];
            while(true){
                boolean found=false;
                for(int j=0;j<arr.length;j++){
                    if(arr[j]==num+1){
                        count++;
                        num++;
                        found=true;
                        break;
                    }
                }
                if(!found) break;
            }
            if(count>max){
                max=count;
            }
        }
        System.out.println("Longest Consecutive Length: "+max);
    }
}