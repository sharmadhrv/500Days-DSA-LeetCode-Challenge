package arrays.longestcontinousincreasingsubsequence674;

public class LongestContinousIncreasingSubsequence {

    public int findLengthOfLCIS(int[] nums) {
        int left = 0;
        int right = 1;
        int maxLength = 1;
        while(right < nums.length)
        {
            if(nums[right] <= nums[right-1])
                left = right;

            maxLength = Math.max(maxLength, right-left+1);
            right++;
        }
        return maxLength;
    }
}
