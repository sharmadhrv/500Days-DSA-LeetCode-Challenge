package dynamicProgramming.wildcardmatching44;

import java.util.Arrays;

public class WildCardMatching {

    public boolean isMatch(String s, String p) {

        int n = s.length();
        int m = p.length();

        int[][] dp = new int[n][m];

        for(int[] rows: dp)
            Arrays.fill(rows,-1);

        return backtrack(0,0,s,p,dp);
    }

    private boolean backtrack(int i ,int j , String s, String p, int[][] dp)
    {
        if(i == s.length() && j == p.length()) return true;
        if(j == p.length()) return false;

        if(i == s.length())
        {
            for(int k =j;k<p.length();k++)
                if(p.charAt(k) != '*')
                    return false;
            return true;
        }

        if(dp[i][j] != -1) return dp[i][j]==1;


        boolean result;
        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?')
            result = backtrack(i+1, j+1, s ,p, dp);

        else if(p.charAt(j) == '*'){
            boolean useStar = backtrack(i+1, j , s,p,dp);
            boolean skipStar = backtrack(i,j+1, s,p,dp);

            result = useStar || skipStar;
        }
        else result = false;

        dp[i][j] = result ? 1 : 0;

        return result;
    }
}

