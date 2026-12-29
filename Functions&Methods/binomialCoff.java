
public class binomialCoff {
    public static int factorial(int n){
         int f= 1;

        for(int i = 1; i <=n; i++){
            f *= i;
        }
        return f;
    }
    public static int Coefficient(int n, int r){
        int a = factorial(n);
        int b = factorial(r);
        int c = factorial(n-r);
        return a/(b*c);
    }
    public static void main(String[] args) {
        int result = Coefficient(5,2);
        System.out.println(result);
        
    }
}
