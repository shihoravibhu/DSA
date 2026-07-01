import java.util.Arrays;
import java.util.Scanner;

public class Fibbonaci{

    public static int fib(int dp[] , int n){

        if(n <= 1){
            return n;
        }

        if(dp[n] != -1) return dp[n];

        return dp[n] = fib(dp , n - 1 ) + fib(dp , n - 2);
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        int dp[] = new int[n+1]; 
        
        Arrays.fill(dp,-1);

        System.out.println("Fibonacci series " + n + "th term:");

        System.out.println(fib(dp , n));

        sc.close();
    }
}