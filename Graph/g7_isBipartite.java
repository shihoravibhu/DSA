// 785. Is Graph Bipartite?

import java.util.*;

public class g7_isBipartite {

    // BFS function to check if the component starting from 'start' is bipartite
    public boolean check(int start, int[] color, int[][] graph) {
        Queue<Integer> q = new LinkedList<>();
        
        // Start with first node and assign color 0
        q.add(start);
        color[start] = 0;

        // Standard BFS loop
        while (!q.isEmpty()) {
            int node = q.poll();  // remove from queue

            // Traverse all neighbors of current node
            for (int nei : graph[node]) {

                // If neighbor is not colored yet
                if (color[nei] == -1) {
                    // Assign opposite color of current node
                    color[nei] = 1 - color[node];
                    q.add(nei);
                } 
                // If neighbor has the same color as current node → not bipartite
                else if (color[nei] == color[node]) {
                    return false;
                }
            }
        }
        // If no conflicts found → component is bipartite
        return true;
    }

    public boolean checkByDFS(int node , int colr , int[] color , int[][] graph){

        color[node] = colr;

        for(int it : graph[node]){

            if(color[it] == -1){        //color nathi thyo
                if(checkByDFS(it,1-colr,color,graph) == false) return false;
            }
            else if(color[it] == color[node]){
                return false;
            }
        }

        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int v = graph.length;  // number of vertices

        // Step 1: Initialize color array with -1 (means "not colored")
        int[] color = new int[v];
        Arrays.fill(color, -1);

        // Step 2: Check each component of the graph
        for (int i = 0; i < v; i++) {
            // Only call BFS/DFS if the node hasn't been colored yet
            if (color[i] == -1) {


                // if (!check(i, color, graph)) {   // For BFS
                //     return false; // if any component is not bipartite → return false
                // }

                if(!checkByDFS(i,0,color,graph)){       // For DFS
                    return false;
                }
            }
        }

        // Step 3: If all components are bipartite
        return true;
    }




    public static void main(String[] args) {
        
    }
}
