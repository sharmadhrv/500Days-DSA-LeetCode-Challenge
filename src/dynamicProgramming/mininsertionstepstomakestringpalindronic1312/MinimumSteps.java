package dynamicProgramming.mininsertionstepstomakestringpalindronic1312;

public class MinimumSteps {

    public int minInsertions(String s) {

        int n = s.length();

        String s2 = new StringBuilder(s).reverse().toString();
        int count = lcs(s,s2);

        return n - count;
    }

    private int lcs(String text1, String text2)
    {
        int n = text1.length();
        int[][] dp = new int[n+1][n+1];

        for(int i = n-1;i>=0;i--)
        {
            for(int j = n-1;j>=0;j--)
            {
                if(text1.charAt(i)== text2.charAt(j))
                {
                   dp[i][j] = 1 +  dp[i+1][j+1];
                }
                else {
                    int notPick1 = dp[i][j+1];
                    int notPick2 = dp[i+1][j];

                    dp[i][j] = Math.max(notPick1, notPick2);
                }
            }
        }
        return dp[0][0];
    }

}
