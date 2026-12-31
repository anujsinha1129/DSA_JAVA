public class que_03_sorted_array {
    boolean arraySortedOrNot(int[] arr, int n) {
       for (int i=0;i<n-1;i++){
        if (arr[i]>arr[i+1]){
            return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        que_03_sorted_array obj=new que_03_sorted_array();
        int arr[]={34,43,76,98,99};
        if (obj.arraySortedOrNot(arr, arr.length)){
            System.out.println("The array is sorted ");
        }
        else{
            System.out.println("The array is not sorted");
        }
    }
}
