package dynamicProgramming.subsequence;

public class SubSequence {

    public int countElementEqualsToSum(int[] nums, int target)
    {
        int n = nums.length;
        int ans = backtrack(0,target,n,nums);
        return ans;
    }

    private int backtrack(int index, int sum, int n , int[] nums)
    {
        if(index==n) {
            if(sum == 0) return 1;
            else return 0;
        }

        int take = backtrack(index+1, sum - nums[index], n , nums);
        int notTake = backtrack(index+1, sum, n,nums);

        return take+ notTake;
    }


}
