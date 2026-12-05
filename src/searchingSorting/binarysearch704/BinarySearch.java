package searchingSorting.binarysearch704;

public class BinarySearch {

    public int binarySearch(int[] nums,int target)
    {
        int start = 0;
        int end= nums.length-1;
        while(start<=end)
        {
            int mid = (start+end)/2;

            if(nums[mid] == target)
                return mid;
            else if(nums[mid] > target)
            {
                end = mid-1;
            }
            else start = mid+1;
        }
        return -1;

    }

}
