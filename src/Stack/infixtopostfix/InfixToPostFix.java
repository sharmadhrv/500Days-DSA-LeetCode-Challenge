package Stack.infixtopostfix;

import java.util.Stack;

public class InfixToPostFix {

    public static void main(String[] args) {
        System.out.println(infixToPostfix("a+b*c^d+9"));
        System.out.println(infixToPostfix2("2+3*4-(5-4)"));
    }

      public static  String infixToPostfix(String s) {
        StringBuilder sb = new StringBuilder();
        char[] stack = new char[s.length()];
        int top = -1;
        for(char c : s.toCharArray())
        {
            if((c>='A' && c<='Z')||
                    (c>='a' && c<='z')||
                    (c>='0' && c<='9'))
            {
                sb.append(c);
            }
            else if(c == ')')
            {
                while(top !=-1 && stack[top] !='(')
                {
                    sb.append(stack[top--]);
                }
                top--;
            } else if (c == '(') {
                stack[++top] = c;
                
            } else {
                if (top == -1)
                    stack[++top] = c;
                else {
                    while (top !=-1 &&
                            (priority(c) < priority(stack[top]) || (priority(c) == priority(stack[top])
                            &&  c!='^' ))) {
                        sb.append(stack[top--]);
                    }
                    stack[++top] = c;
                }
            }
        }
        while(top !=-1)
            sb.append(stack[top--]);
        return sb.toString();
    }

    private static  int priority(char c)
    {
        return switch (c) {
            case '^' -> 3;
            case '*', '/' -> 2;
            case '+', '-' -> 1;
            default -> -1;
        };
    }

    public static  String infixToPostfix2(String s) {
        StringBuilder sb = new StringBuilder();

        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray())
        {
            if(c>='1' && c<='9')
            {
                sb.append(c);
            }
            else if(c=='(')
            {
                stack.push(c);
            }
            else if(c==')')
            {
                while(!stack.isEmpty() && stack.peek()!='(')
                    sb.append(stack.pop());
                stack.pop();
            }
            else{
                while(!stack.isEmpty() && priority(stack.peek()) > priority(c)
                || (priority(stack.peek())==priority(c) && c !='^'))
                {
                    sb.append(stack.pop());
                }
                stack.push(c);
            }
        }
        while(!stack.isEmpty())
            sb.append(stack.pop());
        return sb.toString();
    }

}
