package Stack.basiccalculator227;

import Stack.infixtoprefix.InfixToPrefix;

import java.util.Stack;

public class BasicCalculator {

    public int calculate(String s) {

        String postFix = postFix(s);
        int op1,op2;

        Stack<Integer> stack = new Stack<>();
        String[] str = postFix.trim().split(" ");

        for(String token : str)
        {
            if(Character.isDigit(token.charAt(0)))
            {
                stack.push(Integer.parseInt(token));
            }
            else{
                op2 = stack.pop();
                op1 = stack.pop();
                if(token.equals("+"))
                    stack.push(op1 + op2);
                else if(token.equals("-"))
                    stack.push(op1 - op2);
                else if(token.equals("*"))
                    stack.push(op1 * op2);
                else if(token.equals("/"))
                    stack.push(op1 / op2);
            }
        }
        return stack.peek();
    }

    private String postFix(String s)
    {
        Stack<Character> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();

       for(int i =0;i<s.length();i++)
       {
           if(s.charAt(i)==' ') continue;

           if(Character.isDigit(s.charAt(i)))
           {
               while(i<s.length() && Character.isDigit(s.charAt(i)))
                   sb.append(s.charAt(i++));
               sb.append(" ");
               i--;
           }
           else{
               while(!stack.isEmpty() && priority(s.charAt(i) )<= priority(stack.peek()))
                   sb.append(stack.pop()).append(" ");
               stack.push(s.charAt(i));
           }
       }

        while(!stack.isEmpty())
            sb.append(stack.pop()).append(' ');
        return sb.toString();
    }

    private int priority(char c)
    {
        return switch (c) {
            case '^' -> 3;
            case '*', '/' -> 2;
            case '+', '-' -> 1;
            default -> 0;
        };
    }
}
