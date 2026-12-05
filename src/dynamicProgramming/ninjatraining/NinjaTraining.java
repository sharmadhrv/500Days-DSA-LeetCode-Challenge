package dynamicProgramming.ninjatraining;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class NinjaTraining {

    public int ninjaTraining(int[][] matrix)
    {

        int[][] dp = new int[matrix.length][4];
        for(int[] row : dp)
            Arrays.fill(row,-1);

        int ans = helper(matrix.length-1,3,dp,matrix);
        return ans;
    }

    private int helper(int i ,int last, int[][] dp ,  int[][] matrix)
    {
        if(i==0)
        {
            int max = 0;
            for(int act=0;act<3;act++) {
                if (act != last)
                    max = Math.max(matrix[0][act], max);
            }
            return max;
        }
        if(dp[i][last] !=-1) return dp[i][last];

        int max = 0;

        for(int act=0;act<3;act++) {
            if (act != last)
                max = Math.max(max,helper(i-1,act,dp,matrix) + matrix[i][act]);
            }
        dp[i][last] = max;
        return max;
    }

}
