package arrays.uniquenumberofoccurences1207;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UniqueNumberOccurence {

    public boolean uniqueOccurrences(int[] arr) {

        Map<Integer,Integer> map = new HashMap<>();
        for(int i : arr)
        {
            if(map.containsKey(i))
            {
                int value = map.get(i);
                map.put(i,value+1);
                // or map.compute(i,(k,value)->value+1;
            }
            else map.put(i,0);
        }

        List<Integer> temp = new ArrayList<>();
        for(int value : map.values()) {
            if (temp.contains(value))
                return false;
            temp.add(value);
        }
        return true;
    }
}
