package dynamicProgramming.houserobber198;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HouseRobber {

    public int rob(int[] nums) {

        List<Integer> dp = new ArrayList<>(Collections.nCopies(nums.length,-1));
        return dp.get(nums.length);
    }

    private int helper(int i , int[] nums,List<Integer> dp)
    {
       if(i<0) return 0;

       if(dp.get(i)!=-1) return dp.get(i);

       int rob = helper(i-2,nums,dp) + nums[i];
       int skip = helper(i-1,nums,dp) ;
       dp.set(i,Math.max(rob,skip));
       return Math.max(rob,skip);
    }

    //Tabulation
    public int rob2(int[] nums)
    {
        List<Integer> dp = new ArrayList<>();
        dp.add(nums[0]);
        dp.add(Math.max(dp.get(0),nums[1]));
        for(int i =2;i<nums.length;i++)
        {
            int rob = nums[i] + dp.get(i-2);
            int skip = dp.get(i-1);
            dp.add(Math.max(rob,skip));
        }
        return dp.get(nums.length-1);
    }

}
