package dynamicProgramming.coinchange2nd518;

import java.util.Arrays;

public class UnBoundKnapsack {

    public int change(int amount, int[] coins) {

        int n = coins.length;
        int[][] dp = new int[n][amount+1];

        for(int[] rows : dp)
            Arrays.fill(rows, -1);

        int count = backTrack(0,amount, n,coins,dp);
        return  count;
    }

    private int backTrack(int index, int sum, int n , int[] nums, int[][] dp)
    {
        if(sum == 0) return 1;
        if(index==n || sum < 0) return 0;

        if(dp[index][sum] != -1) return dp[index][sum];

        int take = 0;
        if(sum >= nums[index])
        {
            take = backTrack(index, sum - nums[index],n,nums,dp);
        }
        int notTake = backTrack(index+1, sum, n , nums, dp);

        return dp[index][sum] = take + notTake;
    }
}
