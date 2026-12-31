public class que_02_odd_digit {
    public int countOdd(int[] arr, int n) {
       int count=0;
       for (int i=0;i<n;i++){
        if (arr[i]%2!=0){
            count+=1;
        }
       }
       return count;
    }
    public static void main(String[] args) {
        que_02_odd_digit obj =new que_02_odd_digit();
        int arr[]={1,2,3,4,5,6,7,8,9};
        System.err.println("Total odd number is "+ obj.countOdd(arr, arr.length));
    }
}
