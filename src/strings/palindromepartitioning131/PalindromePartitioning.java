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
        if(start == s.length()){
            ans.add(new ArrayList<>(list));
            return;
        }

        if(end == s.length()){
            return;
        }

        String subStr = s.substring(start,end+1);
        if(isPalindrome(subStr)) {
            list.add(subStr);

            backTracking(s, start + 1, end + 1, list, ans);
            list.removeLast();
        }

        backTracking(s,start,end+1, list, ans);
    }

    private void backTracking2(int start, String s, List<String> list, List<List<String>> ans)
    {
        if(start == s.length()) {
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int end = start;end<s.length();end++)
        {
            String subStr = s.substring(start,end+1);
            if(isPalindrome(subStr)) {
                list.add(s.substring(start, end));
                backTracking2(start + 1, s, list, ans);
                list.removeLast();
            }
        }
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
