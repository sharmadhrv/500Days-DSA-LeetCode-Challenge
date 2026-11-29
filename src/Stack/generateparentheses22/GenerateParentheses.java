package Stack.generateparentheses22;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class GenerateParentheses {

    public List<String> generateParenthesis(int n) {

        Stack<Character> stack = new Stack<>();

        List<String> ans = new ArrayList<>();

        backTrack(0,0,n,stack,ans);

        return ans;

    }

    private void backTrack(int open, int close, int n ,Stack<Character> stack,List<String> ans)
    {
        if(open == n && close == n)
        {
            StringBuilder sb = new StringBuilder();
            for(char c : stack)
                sb.append(stack.pop());
            ans.add(sb.toString());
            return;
        }

        if(open < n) {
            stack.push('(');
            backTrack(open+1, close, n, stack,ans);
            stack.pop();
        }

        if(close < open)
        {
            stack.push(')');
            backTrack(open,close+1,n,stack,ans);
            stack.pop();
        }
    }
}
