package recursion.combinationsum3rd216;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum{

    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        backtrack(0,0,k,n, list,ans);
        return ans;
    }

    private void backtrack(int index, int sum ,int k , int n ,
                           List<Integer> list, List<List<Integer>> ans)
    {
        if(sum == n)
        {
            if(list.size()==k) {
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        if(index == 9|| list.size()==k || sum> k) return;

        list.add(index);
        backtrack(index+1,sum + index, k,n, list,ans);

        list.removeLast();
        backtrack(index+1,sum , k,n, list,ans);
    }
}
