package dynamicProgramming.coinchange322;

import java.util.Arrays;

public class CoinChange {

    public int coinChange(int[] coins, int amount)
    {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];

        for(int[] rows : dp)
            Arrays.fill(rows,-1);

        int ans = backtrack(0,amount,n,coins,dp);
        return ans >= (int)1e9 ? -1 : 0;
    }
    private int backtrack(int index, int sum, int n , int[] coins, int[][] dp)
    {
        if(sum == 0) return 0;
        if(index == n) return (int)1e9;

        if(dp[index][sum] != -1) return dp[index][sum];

        int take = 0;
        if(sum >= coins[index])
            take = backtrack(index, sum-coins[index],n,coins,dp);
        int notTake = backtrack(index+1, sum,n,coins,dp);

        return dp[index][sum] = Math.min(take, notTake);
    }

}
