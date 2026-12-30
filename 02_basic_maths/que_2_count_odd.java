public class que_2_count_odd {
    public int countOddDigit(int n) {
        if (n==0){
            return 0;
        }
        int count=0;
        while(n>0){
            int r=n%10;
            if (r%2!=0){
                count+=1;
            }
            n=n/10;
        }
        return count;

    }
    public static void main(String[] args) {
        que_2_count_odd obj = new que_2_count_odd();
        int n = 12345;
        System.out.println("Number of odd digits in " + n + " is: " + obj.countOddDigit(n));
        
    }
}

