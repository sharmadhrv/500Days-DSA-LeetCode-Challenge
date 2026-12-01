package strings.palindromepartitioning131;

import java.util.ArrayList;
import java.util.List;

public class PalindromePartitioning {

    public List<List<String>> partition(String s) {

        List<List<String>> ans = new ArrayList<>();
        List<String> list = new ArrayList<>();

        backTracking(s,0,0,list,ans);

        return ans;
    }

    private void backTracking(String s, int start , int end, List<String> list, List<List<String>> ans)
    {
        if(start == s.length()) return;

        if(end == s.length()){
            ans.add(new ArrayList<>(list));
            backTracking(s,start+1, start+1, list,ans);
            return;
        }

        String subStr = s.substring(start,end+1);
        if(isPalindrome(subStr))
            list.add(subStr);

        backTracking(s,start,end+1,list,ans);
        list.removeLast();
    }

    private boolean isPalindrome(String str)
    {
        int i = 0, j = str.length()-1;

        while(i<j)
        {
            if(str.charAt(i) != str.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}
