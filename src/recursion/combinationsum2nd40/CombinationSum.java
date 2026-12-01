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
                           List<Integer> list,List<List<Integer>> ans) {
        if (sum == target){
            ans.add(new ArrayList<>(list));
        return;
    }

        for(int i = index; i<candidates.length;i++)
        {
            if(sum > target) break;

            if(i > index && candidates[i] == candidates[i-1])
                continue;

            list.add(candidates[i]);
                backTrack(i+1,candidates,sum+candidates[i],target,list,ans);
                list.removeLast();
        }
    }
}
