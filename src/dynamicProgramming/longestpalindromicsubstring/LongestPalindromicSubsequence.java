package dynamicProgramming.longestpalindromicsubstring;

public class LongestPalindromicSubsequence {

    public int longestPalindromeSubseq(String s) {

        String s2 = new StringBuilder(s).reverse().toString();

        return lcs(s,s2);
    }

    private int lcs(String text1, String text2)
    {
        int n = text1.length();
        int m  = text2.length();

        int[][] dp = new int[n+1][m+1];

        for(int i =n-1;i>=0;i--)
        {
            for(int j = m-1;j>=0;j--)
            {
                if(text1.charAt(i)==text2.charAt(j))
                {
                    dp[i][j] = 1 + dp[i+1][j+1];
                }
                else{
                    int notTake1 = dp[i+1][j];
                    int notTake2 = dp[i][j+1];
                    dp[i][j] = Math.max(notTake1, notTake2);
                }
            }
        }
        return dp[0][0];
    }
}
