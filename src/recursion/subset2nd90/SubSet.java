package recursion.subset2nd90;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubSet {

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        Arrays.sort(nums);
        backTrack(0,nums,list,ans);
        return ans;
    }

    private void backTrack(int index, int[] nums, List<Integer> list,List<List<Integer>> ans)
    {
        ans.add(new ArrayList<>(list));

        for(int i=index;i<nums.length;i++)
        {
            if(i> index && nums[i]==nums[i-1]) continue;

            list.add(nums[i]);
            backTrack(i+1,nums,list,ans);
            list.removeLast();
        }
    }
}
