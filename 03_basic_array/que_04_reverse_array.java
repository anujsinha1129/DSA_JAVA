import java.util.Arrays;
public class que_04_reverse_array {
    public void reverse(int[] arr, int n) {
        int start = 0;
        int end = n - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int n = arr.length;
        que_04_reverse_array obj = new que_04_reverse_array();
        obj.reverse(arr, n);
        System.out.println("Reversed Array: " + Arrays.toString(arr));
    }
}