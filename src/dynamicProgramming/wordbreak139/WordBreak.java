package dynamicProgramming.wordbreak139;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {

    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);

        int maxLength = 0;
        for(String word : wordDict)
            maxLength = Math.max(maxLength, word.length());

        boolean[] dp = new boolean[s.length()+1];

        dp[0] = true;

        for(int i =1;i<=s.length();i++)
        {
            StringBuilder sb = new StringBuilder();
            for(int j =Math.max(0,i-maxLength);j<=i;j++)
            {
                if(dp[j] && set.contains(s.substring(j,i))){
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }

    public boolean wordBreak2(String s, List<String> wordDict)
    {
        Set<String> set = new HashSet<>(wordDict);

        int[] dp = new int[s.length()];

        Arrays.fill(dp,-1);

        return backtrack(0,s,set,dp);
    }

    private boolean backtrack(int i, String s, Set<String> set, int[] dp)
    {
        if(i==s.length()) return true;

        if(dp[i]!=-1) return dp[i]==1;

        for(int j = i;j<s.length();j++)
        {
            if(set.contains(s.substring(i,j+1))) {
                if (backtrack(j+1, s, set, dp)) {
                    dp[i] = 1;
                    return true;
                }
            }
        }
        dp[i]= 0;
        return false;
    }
}
