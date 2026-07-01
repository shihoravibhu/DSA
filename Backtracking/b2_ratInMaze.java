package Backtracking;

import java.util.ArrayList;
import java.util.Collections;

public class b2_ratInMaze {
    
    private static boolean isSafe(int newx,int newy,int[][] visited,int[][] maze,int n){
        
        if( (newx >= 0 && newx < n) && (newy >= 0 && newy < n) && (maze[newx][newy] == 1) && (visited[newx][newy] == 0)){
            return true;
        }
        
        return false;
    }
    private static void solve(int x,int y,int[][] maze,ArrayList<String> ans,int[][] visited,int n,StringBuilder path){
        
        if(x == n-1 && y == n-1){
            ans.add(path.toString());
            return;
        }
        
        // down , left , right , up
        
        // for down
        
        int newx = x+1;
        int newy = y;
        
        if(isSafe(newx , newy , visited , maze , n)){
            visited[newx][newy] = 1;
            path.append("D");
            solve(newx,newy,maze,ans,visited,n,path);
            path.deleteCharAt(path.length()-1);
            visited[newx][newy]=0;
        }
        
        // for left
        
        newx = x;
        newy = y-1;
        
        if(isSafe(newx , newy , visited , maze , n)){
            visited[newx][newy] = 1;
            path.append("L");
            solve(newx,newy,maze,ans,visited,n,path);
            path.deleteCharAt(path.length()-1);
            visited[newx][newy]=0;
        }
        
        // for right
        
        newx = x;
        newy = y+1;
        
        if(isSafe(newx , newy , visited , maze , n)){
            visited[newx][newy] = 1;
            path.append("R");
            solve(newx,newy,maze,ans,visited,n,path);
            path.deleteCharAt(path.length()-1);
            visited[newx][newy]=0;
        }
        
        // for up
        
        newx = x-1;
        newy = y;
        
        if(isSafe(newx , newy , visited , maze , n)){
            visited[newx][newy] = 1;
            path.append("U");
            solve(newx,newy,maze,ans,visited,n,path);
            path.deleteCharAt(path.length()-1);
            visited[newx][newy]=0; // bactracking
        }
        
        
    }
    public ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        ArrayList<String> ans = new ArrayList<>();
        int n = maze.length;
        
        if(maze[0][0] == 0){
            return ans;
        }
        
        int[][] visited = new int[n][n];
        
        visited[0][0]=1;
        
        int x = 0, y = 0;
        
        solve(x,y,maze,ans,visited,n,new StringBuilder());
        
        Collections.sort(ans);
        
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
    
