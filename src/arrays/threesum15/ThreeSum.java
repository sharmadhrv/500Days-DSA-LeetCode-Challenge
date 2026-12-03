package arrays.threesum15;

import java.util.*;

public class ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {

        Set<List<Integer>> ansSet = new HashSet<>();
        for(int i =0;i<nums.length;i++)
        {
            Set<Integer> set = new HashSet<>();
            for(int j =i+1;j<nums.length;j++)
            {
                int k = -(nums[i]+nums[j]);
                if(set.contains(k))
                {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(k);
                    Collections.sort(temp);
                    ansSet.add(temp);
                }
                set.add(nums[j]);
            }
        }
        return new ArrayList<>(ansSet);
    }


    public List<List<Integer>> threeSome2(int[] nums)
    {
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);
        int i=0,j,k;

        while(i<nums.length-2)
        {
            j = i+1;
            k = nums.length-1;

            while(j<k) {
                int sum = nums[i] + nums[j] + nums[k];

                if (sum == 0) {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);

                    ans.add(temp);

                    int prevJ = nums[j];
                    while (j < k && nums[j] == prevJ)
                        j++;

                    int prevK = nums[k];
                    while (k > j && nums[k] == prevK)
                        k--;
                }

                if (sum > 0)
                    k--;
                else if(sum < 0) j++;
            }

                int prevI = nums[i];
                while(i<nums.length && nums[i] == prevI)
                    i++;
        }
        return ans;
    }
}
