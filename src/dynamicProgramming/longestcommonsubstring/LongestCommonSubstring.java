package dynamicProgramming.longestcommonsubstring;

public class LongestCommonSubstring {

    public int longestCommonSubString(String text1, String text2)
    {
        int n = text1.length();
        int m = text2.length();

        int[][] dp = new int[n+1][m+1];

        int maxLength = 0;
        for(int i =n-1;i>=0;i--)
        {
            for(int j = m-1;j>=0;j--)
            {
                if(text1.charAt(i)==text2.charAt(j))
                    dp[i][j] = 1+dp[i+1][j+1];
                else dp[i][j] = 0;

                maxLength = Math.max(maxLength, dp[i][j]);
            }
        }
        return maxLength;
    }

}
