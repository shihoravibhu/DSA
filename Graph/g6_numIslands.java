// 200. Number of Islands

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class g6_numIslands {
    // BFS function to explore an entire island starting from (i, j)
    private void bfs(char[][] grid, int i, int j, Set<String> visited,
                     int[][] directions, int n, int m) {

        Queue<int[]> q = new LinkedList<>();

        // Mark the starting cell as visited and push into queue
        visited.add(i + "," + j);
        q.add(new int[]{i, j});

        // BFS traversal
        while (!q.isEmpty()) {
            int[] point = q.poll();
            int row = point[0], col = point[1];

            // Explore all 4 directions (up, right, down, left)
            for (int[] direction : directions) {
                int nr = row + direction[0];
                int nc = col + direction[1];

                // If neighbor is inside the grid, is land ('1'), and not visited yet
                if (nr >= 0 && nr < n && nc >= 0 && nc < m &&
                    grid[nr][nc] == '1' && !visited.contains(nr + "," + nc)) {
                    
                    // Add neighbor to queue and mark as visited
                    q.add(new int[]{nr, nc});
                    visited.add(nr + "," + nc);
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        int n = grid.length;       // number of rows
        int m = grid[0].length;    // number of columns
        int isLands = 0;           // answer: count of islands

        Set<String> visited = new HashSet<>();  // stores visited land cells

        // possible moves (row,col): up, right, down, left
        int[][] directions = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

        // Traverse the grid
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                // If we find an unvisited land cell ('1'), that's a new island
                if (grid[i][j] == '1' && !visited.contains(i + "," + j)) {
                    isLands++; // found a new island
                    bfs(grid, i, j, visited, directions, n, m); // explore whole island
                }
            }
        }

        return isLands; // return total number of islands found
    }
    public static void main(String[] args) {
        
    }
}
