package dynamicProgramming.distinctsubsequence115;

import java.util.Arrays;

public class DistinctSubSequence {

    public int numDistinct(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[][] dp = new int[n+1][m+1];

        for(int[] rows : dp)
        {
            Arrays.fill(rows,-1);
        }

        int count = backtrack(0,0,s,t,dp);
        return count;
    }

    private int backtrack(int i, int j, String s, String t, int[][] dp)
    {
        if(j== t.length()) return 1;
        if(i == s.length()) return 0;

        if(dp[i][j] != -1) return dp[i][j];
        int take = 0;
        if(s.charAt(i)==s.charAt(j))
            take = backtrack(i+1,j+1, s,t,dp);

        int notTake = backtrack(i+1,j,s,t,dp);

        return dp[i][j] = take + notTake;
    }
}
