package dynamicProgramming.partitionequalsubsetsum416;

import java.util.Arrays;

public class PartitionEqualSubSetSum {

    public boolean canPartition(int[] nums) {

        int target = 0;
        for(int i : nums)
            target +=i;
        if(target %2 !=0) return false;

        int[][] dp = new int[nums.length][target+1];
        for(int[] row: dp)
            Arrays.fill(row,-1);

        boolean result = helper(0,0,target/2,nums,dp);
        return result;
    }

    private boolean helper(int index,int sum,int target, int[] nums, int[][] dp)
    {
        if(sum == target) return true;
        if(index == nums.length || sum > target) return false;

        if(dp[index][sum] != -1)
            return dp[index][sum]==1;

        //take the element
        boolean take = helper(index+1, sum + nums[index],target, nums,dp);

        //not take
        boolean notTake = helper(index+1,sum,target,nums,dp);

        dp[index][sum] = (take || notTake) ? 1 : 0;

        return take || notTake;
    }
}
