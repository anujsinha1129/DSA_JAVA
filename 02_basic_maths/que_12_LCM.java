public class que_12_LCM {
    public int LCM(int n1, int n2) {
        int p=1;
        for (int i=2;i<Math.min(n1,n2);i++){
            while(n1%i==0 && n2%i==0){
                p=p*i;
                n1=n1/i;
                n2=n2/i;
            }
        }
        return p*n1*n2;

    }
    public static void main(String[] args) {
        int n1=4;
        int n2=6;
        que_12_LCM obj = new que_12_LCM();
        System.out.println("The lcm of "+ n1 + " and "+ n2 + " is "+ obj.LCM(n1, n2));
    }
}
