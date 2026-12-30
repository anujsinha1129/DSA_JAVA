public class que_6_fact {
    public int factorial(int n) {
        int fac=1;
        if (n==0){
            return 1;
        }
        while (n>0){
            fac=fac*n;
            n--;

        }
        return fac;
    }
    public static void main(String[] args) {
        que_6_fact obj = new que_6_fact();
        int n = 5;
        System.out.println("factorial of " + n + " is: " + obj.factorial(n));
    }
}

