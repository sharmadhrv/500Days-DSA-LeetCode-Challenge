package searchingSorting.longestincreasingsubsequence300;

import java.util.ArrayList;
import java.util.List;

public class LIS {

    public int lengthOfLIS(int[] nums) {

        List<Integer> temp = new ArrayList<>();
        for(int i =0;i<nums.length;i++)
        {
            int num = nums[i];
            int lowerBound = lowerBound(temp,num);
            if(lowerBound == temp.size())
                temp.add(num);
            else
                temp.set(lowerBound,num);
        }
        return temp.size();
    }

    private int lowerBound(List<Integer> temp, int target)
    {
        int start =0;
        int end = temp.size()-1;
        int ans = temp.size();
        while(start <= end)
        {
            int mid = start + (end-start)/2;
            if(temp.get(mid) >= target)
            {
                ans = mid;
                end = mid-1;
            }
            else start = mid+1;
        }
        return ans;
    }
}
