package recursion.uniquepaths62;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UniquePath {

    public int uniquePaths(int m, int n) {

       int[][] dp = new int[m][n];
       for(int[] rows: dp)
           Arrays.fill(rows,-1);

        return dfs(0,0,m,n,dp);
    }

    private int   dfs(int row, int col,
    int m , int n,int[][] dp)
    {
       if(row == m-1 && col == n-1)
       {
           return 1;
       }
       if(dp[row][col] !=-1)
       {
           return dp[row][col];
       }

       int down=0,right=0;
       if(row+1<m)
        down = dfs(row+1,col,m,n,dp);
       if(col+1<n)
        right = dfs(row,col+1,m,n,dp);

       int totalPath = down + right;
       dp[row][col] = totalPath;
       return totalPath;
       }
    }

