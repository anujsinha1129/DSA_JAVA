public class que_10_prime_till_n {
    public int primeUptoN(int n) {
        int count=0;
        for (int j=2;j<=n;j++){
            int a=0;
            for (int i=2;i<j;i++){
                if (j%i==0){
                    a+=1;
                }
            }
            if (a==0){
                count+=1;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        que_10_prime_till_n obj=new que_10_prime_till_n();
        int n=10;
        System.out.println("Total Prime number till "+ n + " is "+obj.primeUptoN(n) );
    }
}
