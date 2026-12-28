package dynamicProgramming.longeststringchain1048;

import java.util.Arrays;

public class LongestStringChain {

    public int longestStrChain(String[] words) {

        int n = words.length;
        int[][] dp = new int[n+1][n+1];

        Arrays.sort(words, (a,b)->a.length()-b.length());

        for(int index = n-1;index>=0;index--)
        {
            for(int prev = index-1;prev >=-1;prev--)
            {
                int take = 0;
                if(prev == -1 || isPredecessor(words[prev],words[index]))
                    take = 1+ dp[index+1][index+1];
                int notTake = dp[index+1][prev+1];

                dp[index][prev+1] = Math.max(take, notTake);
            }
        }
        return dp[0][0];
    }

    private boolean isPredecessor(String prev, String curr)
    {
        int i=0,j=0;
        if(prev.length()+1 != curr.length()) return false;

        while(i<prev.length() && j<curr.length())
        {
            if(prev.charAt(i) == curr.charAt(j))
                i++;

            j++;
        }
        return i == prev.length();
    }
}
