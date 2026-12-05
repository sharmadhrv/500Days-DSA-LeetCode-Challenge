package arrays.foursum18;

import java.util.*;

public class FourSum {

    public List<List<Integer>> fourSum(int[] nums, int target) {

       List<List<Integer>> ans = new ArrayList<>();

       Arrays.sort(nums);

       int i=0,j=0,left,right;
       while(i<nums.length-3)
       {
           j = i+1;
           while(j<nums.length-2)
           {
               left = j+1;
               right = nums.length-1;
               while(left < right)
               {
                   long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                   if(sum == (long) target)
                   {
                       List<Integer> temp = new ArrayList<>();
                       temp.add(nums[i]);
                       temp.add(nums[j]);
                       temp.add(nums[left]);
                       temp.add(nums[right]);
                       ans.add(temp);

                       int prevLeft = nums[left];
                       while(left < right && nums[left] == prevLeft)
                           left++;

                       int prevRight  = nums[right];
                       while (right >left && nums[right]==prevRight)
                           right--;

                   }

                   else if(sum > target) right--;
                   else left ++;
               }

               int prevJ = nums[j];
               while(j<nums.length-2 && nums[j]==prevJ)
                   j++;
           }
           int prevI = nums[i];
           while(i<nums.length-3 && nums[i] == prevI)
               i++;
       }
       return ans;
    }
}
