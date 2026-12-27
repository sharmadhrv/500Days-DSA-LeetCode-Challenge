package dynamicProgramming.longestincreasingsubsequence300;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LIS {

    public int lengthOfLIS(int[] nums) {

        int n = nums.length;
        int[][] dp = new int[n][n+1];
        for(int[] row : dp)
            Arrays.fill(row,-1);

        int length = backtrack(0,-1,n,nums,dp);
        return length;
    }

    private int backtrack(int index, int prev, int n , int[] nums, int[][] dp)
    {
        if(index == n) return 0;
        if(dp[index][prev+1] != -1) return dp[index][prev+1];

        //take
        int take=0;
        if(prev == -1 || nums[prev] < nums[index])
            take = 1 + backtrack(index+1, index,n,nums,dp);

        int notTake = backtrack(index+1, prev, n,nums,dp);

        return dp[index][prev+1] = Math.max(take,notTake);

    }
    public int lengthOfLIS2(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n+1][n+1];

        for(int index = n-1;index>=0;index--)
        {
            for(int prev = index-1;prev >=-1;prev--)
            {
                int take = 0;
                if(prev == -1 || nums[prev] < nums[index])
                {
                    take = 1 + dp[index+1][index+1];
                }
                int notTake = dp[index+1][prev+1];

                dp[index][prev+1] = Math.max(take, notTake);
            }
        }
        return dp[0][-1+1];
    }

    public List<Integer> longestLIS(int[] nums)
    {
        int n = nums.length;
        int[][] dp = new int[n+1][n+1];

        for(int index = n-1;index>=0;index--) {
            for (int prev = index - 1; prev >= -1; prev--) {
                int take = 0;
                if (prev == -1 || nums[prev] < nums[index]) {
                    take = 1 + dp[index + 1][index + 1];
                }
                int notTake = dp[index + 1][prev + 1];

                dp[index][prev + 1] = Math.max(take, notTake);
            }
        }

        List<Integer> lis = new ArrayList<>();
        int prev = -1;
        for(int index = 0;index<n;index++)
        {
            int take = 0;
            if(prev == -1 || nums[prev] < nums[index])
            {
                take = 1+dp[index+1][index+1];
            }
            int notTake = dp[index+1][prev+1];
            if(take > 0 && take >= notTake)
            {
                lis.add(nums[index]);
                prev = index;
            }
        }
        return lis;
    }
}
