package arrays.containsduplicate3rd220;

import java.util.ArrayList;
import java.util.List;

public class ContainsDuplicate {

    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {

        List<Integer> list  = new ArrayList<>();

        list.add(nums[0]);
        for(int i =1;i<nums.length;i++)
        {
            if(list.size()>indexDiff)
                list.removeFirst();
            if(Math.abs(list.getFirst()-nums[i])<=valueDiff)
                return true;
            list.add(nums[i]);
        }
        return false;
    }
}
