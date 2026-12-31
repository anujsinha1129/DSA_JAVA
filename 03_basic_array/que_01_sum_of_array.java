public class que_01_sum_of_array {
    public  int sum(int arr[], int n) {
    int sum=0;
    for (int i=0;i<n;i++){
        sum=sum+arr[i];
    }
    return sum;
    }
    public static void main(String[] args) {
        que_01_sum_of_array obj = new que_01_sum_of_array();
        int arr[]={1,2,3,4,5,};
        System.err.println("the sum of array is "+obj.sum(arr, arr.length));
    }
    
}
