package strings.groupanagrams49;

import java.util.*;

public class GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs)
        {
            int[] hash = new int[26];
            for(char c : s.toCharArray())
            {
                hash[c-'a']++;
            }
            map.putIfAbsent(Arrays.toString(hash),new ArrayList<>());
            map.get(Arrays.toString(hash)).add(s);
        }
        List<List<String>> ans = new ArrayList<>();
        for(List<String> temp : map.values())
            ans.add(temp);
        return ans;
    }

}
