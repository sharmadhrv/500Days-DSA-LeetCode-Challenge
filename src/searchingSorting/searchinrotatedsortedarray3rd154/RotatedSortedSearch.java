package searchingSorting.searchinrotatedsortedarray3rd154;

public class RotatedSortedSearch {

        public int findMin(int[] nums) {
            int start = 0;
            int end = nums.length-1;

            while(start < end)
            {
                int mid = start + (end-start)/2;

                if(nums[mid] == nums[start] && nums[mid]==nums[end])
                {
                    start++;
                    end--;
                }
                else if(nums[mid] > nums[end])
                    start = mid+1;
                else
                    end = mid;
            }
            return nums[start];
        }
}
