package recursion.uniquepath2nd63;

import java.util.Arrays;

public class UniquePath {

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        if(obstacleGrid[0][0]==1) return 0;

        int[][] dp = new int[m][n];
        for(int[] row: dp)
            Arrays.fill(row,-1);

       return dfs(0,0,m,n,dp,obstacleGrid);
    }

    private int dfs(int row, int col, int m ,int n , int[][] dp , int[][] obstacleGrid)
    {
        if(row  == m-1 && col==n-1)
        {
            return 1;
        }

        if(dp[row][col] != -1) return dp[row][col];

        int down=0 , right=0;
        if(row+1<m && obstacleGrid[row+1][col] !=1)
            down = dfs(row+1,col,m,n,dp,obstacleGrid);

        if(col+1<n && obstacleGrid[row][col+1] !=1)
            right = dfs(row,col+1,m,n,dp,obstacleGrid);

        int totalPath = down+right;
        dp[row][col] = totalPath;

        return totalPath;
    }
}
