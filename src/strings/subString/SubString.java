package strings.subString;

import java.util.ArrayList;
import java.util.List;

public class SubString {

    public static void main(String[] args)
    {
        String s = "String";
        List<String> ans = new ArrayList<>();

        //generateSubString(s,0,0,ans);

        generateSubStringBYIteration(s,ans);

        for(String str: ans)
            System.out.print(str+ " ");


    }

    private static void generateSubString(String s, int start, int end, List<String> ans)
    {
        if(start == s.length()) return;

        if(end == s.length()) {
            generateSubString(s, start + 1, start + 1, ans);
            return;
        }

        //pick
        ans.add(s.substring(start,end+1));
        generateSubString(s,start,end+1,ans);

    }

    private static void generateSubStringBYIteration(String s, List<String> ans)
    {
        for(int i =0;i<s.length();i++)
        {
            for(int j=i+1;j<=s.length();j++)
                ans.add(s.substring(i,j));
        }
    }

    private static void generateSubStringByLoop(int start, String s, List<String> ans)
    {
        if(start ==s.length()) return ;

        for(int end= start;end<s.length();end++)
        {
            ans.add(s.substring(start,end+1));
        }
        generateSubStringByLoop(start+1,s,ans);
    }
}
