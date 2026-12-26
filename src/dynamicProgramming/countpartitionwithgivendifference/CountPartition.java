package dynamicProgramming.countpartitionwithgivendifference;

import java.util.Arrays;

public class CountPartition {

    public int countPartition(int[] nums, int target)
    {
        int sum = 0;
        for(int i : nums)
            sum += i;

        if(sum - target < 0 && (sum - target) % 2 !=0) return 0;

        int req = (sum - target)/2;

        int n = nums.length;

        int[][] dp = new int[n][req+1];
        for(int[] row : dp)
            Arrays.fill(row,-1);

        int count = backtrack(0,req,n,nums,dp);
        return count;
    }

    public int backtrack(int index, int sum , int n, int[] nums, int[][] dp)
    {
        if(index == n)
        {
            if(sum == 0) return 1;
            return 0;
        }

        if(dp[index][sum] != -1) return dp[index][sum];

        int take = 0;
        if(nums[index] < sum)
            take = backtrack(index+1, sum - nums[index], n , nums, dp);

        int notTake = backtrack(index+1, sum, n, nums, dp);

        return dp[index][sum] = take + notTake;
    }


}
