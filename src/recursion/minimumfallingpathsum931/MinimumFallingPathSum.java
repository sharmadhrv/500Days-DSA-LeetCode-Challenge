package recursion.minimumfallingpathsum931;

import java.util.Arrays;

public class MinimumFallingPathSum {

    public int minFallingPathSum(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        boolean[][] visited = new boolean[m][n];
        int[][] dp = new int[m][n];
        for(int[] row : dp)
            Arrays.fill(row,-1);

        int ans = Integer.MAX_VALUE;
        for(int c =0;c<n;c++)
         ans =  Math.min(ans, dfs(0,c,m,n,matrix,dp,visited));
        return ans;
    }

    private int dfs(int row,int col, int m, int n, int[][] matrix, int[][] dp,boolean[][] visited)
    {
        if(col< 0 || col > n-1) return Integer.MAX_VALUE;

        if(row == m-1 )
            return matrix[row][col];

        if(visited[row][col]) return dp[row][col];

        int down = dfs(row+1,col,m,n,matrix,dp,visited) ;
        int leftDiag  = dfs(row+1,col-1,m,n,matrix,dp,visited) ;
        int rightDiag = dfs(row+1,col+1,m,n,matrix,dp,visited) ;

        int downSum = Math.min(down,Math.min(leftDiag,rightDiag));
        dp[row][col] = matrix[row][col] + downSum;
        visited[row][col] = true;
        return dp[row][col];
    }
}
