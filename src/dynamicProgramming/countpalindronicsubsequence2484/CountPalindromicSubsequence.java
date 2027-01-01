package dynamicProgramming.countpalindronicsubsequence2484;

import java.util.Arrays;

public class CountPalindromicSubsequence {

    private final int MOD = 1000000007;
    public int countPalindromes(String s) {

        String target = "";
        int count = 0;

        for(int a = 0;a<=9;a++)
        {
            for(int b = 0;b<=9;b++)
            {
                target = ""+a+b+'?'+b+a;

                int[][] dp = new int[s.length()][5];
                for(int[] row: dp)
                    Arrays.fill(row, -1);

                count = count + backtrack(0,0,s,target, dp) % MOD;

            }
        }
        return count;
    }

    private int backtrack(int i , int j , String s, String t , int[][] dp)
    {
        if(j == t.length()) return 1;
        if(i == s.length()) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        int take = 0;
        if(s.charAt(i) == t.charAt(j) || t.charAt(j)=='?')
            take = backtrack(i+1,j+1,s,t,dp);

        int notTake = backtrack(i+1,j,s,t,dp);

        return dp[i][j] = (take + notTake) % MOD;
    }
}
