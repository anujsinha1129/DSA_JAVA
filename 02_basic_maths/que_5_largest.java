public class que_5_largest {
     public int largestDigit(int n) {
        int lar=0;
        while (n>0){
            int rem=n%10;
            if (rem>lar){
                lar=rem;
            }
            n=n/10;
        }
        return lar;
    }
    public static void main(String[] args) {
        que_5_largest obj = new que_5_largest();
        int n = 12345;
        System.out.println("Reverse of " + n + " is: " + obj.largestDigit(n));
    }
    
}
