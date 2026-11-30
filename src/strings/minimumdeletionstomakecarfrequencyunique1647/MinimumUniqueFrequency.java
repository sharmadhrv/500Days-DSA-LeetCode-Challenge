package strings.minimumdeletionstomakecarfrequencyunique1647;

import java.util.HashSet;
import java.util.Set;

public class MinimumUniqueFrequency {

    public int minDeletions(String s) {

        int[] hash = new int[26];

        for(char c : s.toCharArray())
        {
            hash[c-'a']++;
        }
        Set<Integer> freq = new HashSet<>();
        int count = 0;
        for(int f : hash)
        {
            while(f>0 && freq.contains(f))
            {
                count++;
                f--;
            }
            if(f>0)
                freq.add(f);
        }
        return count;
    }
}
