// 829. Consecutive Numbers Sum (H)

public class m35_consecutiveNumbersSum {
      public int consecutiveNumbersSum(int n) {
        
        // Every number n can be written as at least one sequence:
        // itself (single number sequence), so count starts at 1.
        int count = 1;

        // We try possible lengths (k) of sequences.
        // Formula: sum of k consecutive numbers = k*x + k*(k-1)/2
        // where x is the starting number.
        // So, n = k*x + k*(k-1)/2  -->  x = (n - k*(k-1)/2) / k
        // For x to be a valid integer, (n - k*(k-1)/2) must be divisible by k.

        // Upper bound for k: when k*(k+1)/2 <= n.
        // That’s roughly k < sqrt(2*n).
        for (int k = 2; k < Math.sqrt(2*n); k++) {

            // Check if sequence of length k is possible
            // (n - (k*(k-1)/2)) must be divisible by k.
            if ( (n - (k * (k - 1) / 2)) % k == 0 ) {
                count++; // valid sequence found
            }
        }

        // Return total number of valid sequences
        return count;
    }
    public static void main(String[] args) {
        
    }
}
