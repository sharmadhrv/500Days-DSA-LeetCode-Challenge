package recursion.expressionaddoperator282;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExpressionAddOperator {

    public List<String> addOperators(String num, int target) {

        List<String> ans = new ArrayList<>();
        backTrack(1,num,target,num.charAt(0)-'0',"",ans);
        return ans;
    }

    private void backTrack(int index,String num, int target ,int value, String exp, List<String> ans)
    {
        if(value==target)
        {
            ans.add(exp);
            return;
        }

        if(index == num.length()-1) return;

        char[] operators = {'+','-','*'};
        for(char op : operators)
        {
            int n = calculate(num.charAt(index)-'0',value,op);
            backTrack(index+1,num,target,n, Integer.toString(value) + op,ans);
        }
    }

    private int calculate(int a, int b, char op)
    {
        switch(op)
        {
            case '+': return a + b;
            case '-': return a-b;
            case '*': return a*b;
            default: break;
        }
        return 0;
    }
}
