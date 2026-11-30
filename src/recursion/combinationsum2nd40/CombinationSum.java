package recursion.combinationsum2nd40;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        backTrack(0,candidates,0,target,list,ans);
        return ans;
    }

    private void backTrack(int index, int[] candidates,int sum, int target,
                           List<Integer> list,List<List<Integer>> ans)
    {
        if(index == candidates.length)
        {
            if(sum == target)
                ans.add(new ArrayList<>(list));
            return;
        }

        if(index>0 && candidates[index] == candidates[index-1] && !list.contains(candidates[index-1]))
        {
            backTrack(index + 1, candidates, sum, target, list, ans);
            return;
        }
        else{
            list.add(candidates[index]);
            backTrack(index+1, candidates,sum+candidates[index], target, list, ans);
            list.removeLast();
        }
        backTrack(index+1,candidates, sum, target, list, ans);
    }

}
