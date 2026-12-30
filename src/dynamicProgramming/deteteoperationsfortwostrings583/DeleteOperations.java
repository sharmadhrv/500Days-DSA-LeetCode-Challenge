package dynamicProgramming.deteteoperationsfortwostrings583;

public class DeleteOperations {

    public int minDistance(String word1, String word2) {

        int n1 = word1.length();
        int n2 = word2.length();

        int[][] dp = new int[n1+1][n2+1];

        for(int i = n1-1;i>=0;i--)
        {
            for(int j = n2-1;j>=0;j--)
            {
                if(word1.charAt(i) == word2.charAt(j))
                    dp[i][j] = 1 + dp[i+1][j+1];
                else{
                    int notTake1 = dp[i+1][j];
                    int notTake2 = dp[i][j+1];

                    dp[i][j] = Math.max(notTake1, notTake2);
                }
            }
        }
        int deletionFromWord1 = n1 - dp[0][0];
        int deletionFromWord2 = n2-dp[0][0];

        return deletionFromWord1 + deletionFromWord2;
    }
}
