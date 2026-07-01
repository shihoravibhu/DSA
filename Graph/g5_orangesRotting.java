// 994. Rotting Oranges

import java.util.LinkedList;
import java.util.Queue;

public class g5_orangesRotting {
     // Helper class to store a cell's coordinates and the time when it becomes rotten
    class Pair {
        int row, col, time;
        Pair(int row, int col, int time) {
            this.row = row;
            this.col = col;
            this.time = time;
        }
    }

    public int orangesRotting(int[][] grid) {

        int n = grid.length;       // number of rows
        int m = grid[0].length;    // number of columns

        Queue<Pair> que = new LinkedList<>();  // BFS queue
        int freshCnt = 0;                      // count of fresh oranges
        int[][] vis = new int[n][m];           // visited array (0 = unvisited, 2 = rotten)

        // Step 1: Traverse the grid
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                // If rotten orange found, push into queue with time = 0
                if (grid[i][j] == 2) {
                    que.add(new Pair(i, j, 0));
                    vis[i][j] = 2; // mark rotten
                } else {
                    vis[i][j] = 0; // not rotten
                }

                // Count fresh oranges
                if (grid[i][j] == 1) freshCnt++;
            }
        }

        int tm = 0;  // keeps track of the total time taken
        int drow[] = {-1, 0, 1, 0}; // row movement: up, right, down, left
        int dcol[] = {0, 1, 0, -1}; // col movement: up, right, down, left
        int count = 0; // number of fresh oranges that became rotten

        // Step 2: BFS traversal
        while (!que.isEmpty()) {
            int r = que.peek().row;
            int c = que.peek().col;
            int t = que.peek().time;

            tm = Math.max(tm, t); // track maximum time
            que.remove();

            // Check 4-directionally adjacent cells
            for (int i = 0; i < 4; i++) {
                int nrow = r + drow[i];
                int ncol = c + dcol[i];

                // If the adjacent cell is valid, fresh, and not yet visited
                if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m &&
                    grid[nrow][ncol] == 1 && vis[nrow][ncol] == 0) {
                    
                    // It becomes rotten
                    que.add(new Pair(nrow, ncol, t + 1));
                    vis[nrow][ncol] = 2;
                    count++; // increase count of rotten oranges
                }
            }
        }

        // Step 3: If not all fresh oranges became rotten, return -1
        if (count != freshCnt) return -1;

        // Otherwise return total time taken
        return tm;
    }
    public static void main(String[] args) {
        
    }
}
