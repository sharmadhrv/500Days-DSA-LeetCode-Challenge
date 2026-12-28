package dynamicProgramming.numberoflongestincreasingsubsequence673;

import java.util.Arrays;

public class NumberOfLIS {

    public int findNumberOfLIS(int[] nums) {

        int n = nums.length;
        int[][] dp = new int[n + 1][n + 1];
        int[][] count = new int[n + 1][n + 1];

        Arrays.fill(count[n],1);

        for(int index = n-1;index>=0;index--)
        {
            for(int prev = index-1;prev>=-1;prev--)
            {
                int take = 0, takeCount=0;
                if(prev==-1 || nums[index] > nums[prev])
                {
                    take = 1+ dp[index+1][index+1];
                    takeCount = count[index+1][index+1];
                }

                int notTake = dp[index+1][prev+1];
                int notTakeCount = count[index+1][prev+1];

                dp[index][prev+1] = Math.max(notTake, take);

                if(take > notTake)
                    count[index][prev+1] = takeCount;
                else if(notTake > take)
                    count[index][prev+1] = notTakeCount;
                else
                    count[index][prev+1] = takeCount + notTakeCount;
            }
        }
        return count[0][0];
    }
}
