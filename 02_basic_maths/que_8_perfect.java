public class que_8_perfect {
     public boolean isPerfect(int n) {
        int b=n;
        int c=0;
        for (int i=1;i<=n/2;i++){
            if (n%i==0){
                c+=i;
            }
        }
        if (c==b){
            return true;
        }
        else {
            return false;
        }

    }
    public static void main(String[] args) {
        que_8_perfect obj=new que_8_perfect();
        int n=6;
        if (obj.isPerfect(n)){
            System.out.println("The number is perfect");
        }
        else{
            System.out.println("The number is not perfect");
        }
    }
}
