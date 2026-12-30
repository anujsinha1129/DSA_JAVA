import java.util.ArrayList;
import java.util.*;

public class que_13_divisor {
    public int[] divisors(int n){
        List<Integer> lst = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                lst.add(i);
            }
        }
        int[] arr= new int[lst.size()];
        for (int i=0;i<lst.size();i++){
            arr[i]=lst.get(i);
        }

        return arr;
    }
    public static void main(String[] args) {
        int n=6;
        que_13_divisor obj= new que_13_divisor();
        System.out.println("All the divisor of the "+n+" is "+Arrays.toString(obj.divisors(n)));
    }
}
