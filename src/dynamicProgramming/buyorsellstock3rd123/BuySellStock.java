package dynamicProgramming.buyorsellstock3rd123;

import java.util.Arrays;

public class BuySellStock {

    public int maxProfit(int[] prices) {

        int n = prices.length;
        int[][][] dp = new int[n][2][3];

        for(int[][] matrix : dp)
            for(int[]  row: matrix)
                Arrays.fill(row,-1);

        int profit = helper(0,1,n,prices,dp,2);
        return profit;
    }

    private int helper(int index, int buy, int n, int[] prices, int[][][] dp, int count)
    {
        if(index == n|| count == 0) return 0;

        if(dp[index][buy][count] != -1)
            return dp[index][buy][count];

        int profit = 0;

        if(buy == 1)
        {
            int buyStock = -prices[index] + helper(index+1, 0,n,prices,dp,count);
            int notBuyStck = helper(index+1, 1, n, prices, dp,count);
           profit =  Math.max(buyStock,notBuyStck);
        }
        else {
            int sellStock = prices[index] + helper(index+1, 1,n,prices, dp, count-1);
            int notSellStock = helper(index+1, 0,n, prices, dp, count);
            profit= Math.max(sellStock,notSellStock);
        }

        return dp[index][buy][count] = profit;
    }
}
