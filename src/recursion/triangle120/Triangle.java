package recursion.triangle120;

import java.util.ArrayList;
import java.util.List;

public class Triangle {

    public int minimumTotal(List<List<Integer>> triangle) {

        int[][] dp = new int[triangle.size()][triangle.size()];

        boolean[][] visited = new boolean[triangle.size()][triangle.size()];
        int ans = dfs(0,0,visited,dp,triangle);
        return ans;
    }

    private int dfs(int row, int col, boolean[][] visited, int[][]dp,List<List<Integer>> triangle)
    {
        if(row==triangle.size()-1 )
            return triangle.get(row).get(col);

        if(visited[row][col]) return dp[row][col];

        int down = dfs(row+1,col,visited,dp,triangle);

        int downRight = dfs(row+1,col+1,visited,dp,triangle);

        int totalSum = triangle.get(row).get(col) + Math.min(down, downRight);
        dp[row][col] = totalSum;
        visited[row][col] = true;
        return totalSum;
    }
}
