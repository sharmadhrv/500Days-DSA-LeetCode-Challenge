package greedy.frogjumpwithkstepsgfg;

import java.util.ArrayList;
import java.util.List;

public class FrogJump {

    public int frogJump(int[] heights, int k) {

        List<Integer> dp = new ArrayList<>();
        dp.add(0);

        for(int i =1;i< heights.length;i++)
        {
            int minCost = Integer.MAX_VALUE;
            for(int j =1;j<=k && j<=i ; j++)
            {
                minCost = Math.min(minCost, dp.get(i-j)+Math.abs(heights[i]-heights[i-j]));
            }
            dp.add(minCost);
        }
        return dp.get(heights.length-1);
    }
}
