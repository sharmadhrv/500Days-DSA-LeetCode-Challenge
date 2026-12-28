package dynamicProgramming.largestdivisibesubset368;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LargestDivisibleSubset {

    public List<Integer> largestDivisibleSubset(int[] nums) {

        int n = nums.length;
        int[][] dp = new int[n+1][n+1];
        Arrays.sort(nums);

        for(int index = n-1;index>=0;index--)
        {
            for(int prev = index-1;prev>=-1;prev--)
            {
                int take = 0;
                if(prev==-1 || nums[index] % nums[prev] ==0)
                {
                    take = 1 + dp[index+1][index+1];
                }
                int notTake = dp[index+1][prev+1];

                dp[index][prev+1] = Math.max(take, notTake);
            }
        }

        List<Integer> list = new ArrayList<>();
        int prev = -1;
        for(int index = 0;index<n;index++)
        {
            int take = 0;
            if(prev == -1 || nums[index] % nums[prev] ==0)
            {
                take = 1+ dp[index+1][index+1];
            }
            int notTake = dp[index+1][prev+1];
            if(take>0 && take >= notTake) {
                list.add(nums[index]);
                prev = index;
            }
        }
        return list;
    }
}
