package dynamicProgramming.buyorsellstock122;

import java.util.Arrays;

public class Stock {

    public int maxProfit(int[] prices) {

        int n  = prices.length;
        int[][] dp = new int[n][2];

        for(int[] row: dp)
            Arrays.fill(row, -1);

        int profit = helper(0,1,prices,n, dp);
        return profit;
    }

    private int helper(int index, int buy,int[] prices, int n,int[][] dp)
    {
        if(index == n)
            return 0;

        if(dp[index][buy] != -1)
            return dp[index][buy];

        int profit=0;
        if(buy==1)
        {
            int buyStock = -prices[index] + helper(index+1, 0 , prices, n, dp);
            int notBuyStock = helper(index+1,1,prices,n, dp);

            profit = Math.max(buyStock, notBuyStock);
        }
        else{
            int sellStock = prices[index] + helper(index+1, 1,prices,n, dp);
            int notSellStock = helper(index+1, 0,prices,n,dp);

             profit = Math.max(sellStock, notSellStock);
        }
        return dp[index][buy] = profit;
    }

}
