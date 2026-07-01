// 3495. Minimum Operations to Make Array Elements Zero (H)

public class m32_minOperations {

class Solution { // O(N∗Log(R))  WhereNIsTheNumberOfQueriesAndRIsTheMaximumValueInTheQueries.

    /**
     * Helper function to calculate the total weighted steps
     * for a given query range [l, r].
     *
     * The number line is divided into blocks of the form: (here weight is step)
     *   [1, 3] → weight 1
     *   [4, 15] → weight 2
     *   [16, 63] → weight 3
     *   ...
     * Each block [L, R] has length (4*L - 1) - L + 1, 
     * and all numbers inside share the same weight.
     *
     * @param l left bound of the query
     * @param r right bound of the query
     * @return total weighted step count for the range [l, r]
     */

    private long solve(int l, int r) {
        long L = 1;       // Left boundary of current block
        long s = 1;       // Weight (increases per block)
        long steps = 0;   // Accumulated weighted steps

        // Process blocks until L exceeds r

        while (L <= r) {
            
            long R = 4 * L - 1; // Right boundary of current block

            // Find overlap of current block [L, R] with query [l, r]
            long start = Math.max(L, (long) l);
            long end = Math.min(R, (long) r);

            // If overlap exists, add its contribution with weight 's'
            if (start <= end) {
                steps += (end - start + 1) * s;
            }

            // Move to next block: increase weight and update L
            s++;
            L = 4 * L;

        }

        return steps;
    }

    /**
     * Main function: Given multiple queries [l, r],
     * computes the minimum operations required for all queries.
     *
     * For each query:
     *   - Compute weighted steps using solve(l, r)
     *   - Since each operation can handle 2 steps,
     *     the required operations = ceil(steps / 2) = (steps + 1) / 2
     *
     * @param queries list of query ranges [l, r]
     * @return total minimum operations required
     */
    public long minOperations(int[][] queries) {
        long result = 0;

        for (int[] query : queries) {

            int l = query[0];
            int r = query[1];

            long steps = solve(l, r);

            // Divide by 2 (rounded up) to convert steps → operations
            result += (steps + 1) / 2;

        }

        return result;
    }
}

    public static void main(String[] args) {
        
    }
}
