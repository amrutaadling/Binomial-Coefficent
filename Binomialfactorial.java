import java.util.Scanner;

public class Binomialfactorial {

    public static int factorialNum(int n) {
        if (n == 0) {
            return 1;
        } else if (n < 0) {
            return -1;
        } else {
            return n*factorialNum(n-1);
        }
    }

    public static int BinCoeff(int n, int r) {
        int n_fact=factorialNum(n);
        int r_fact = factorialNum(r);
        int nmr_fact = factorialNum(n-r);
        return n_fact/(r_fact*nmr_fact); 
    }
    public static void main(String[] args) {
        System.out.print("Enter a n and r for binomial coefficent : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        System.out.println("Binomial Coeffient : "+BinCoeff(n,r));
        
        sc.close();
    }
}
