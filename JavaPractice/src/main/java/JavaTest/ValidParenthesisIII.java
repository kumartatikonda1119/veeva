package JavaTest;

import java.util.Stack;

public class ValidParenthesisIII {
    public static String solution(String s) {
        int n  = s.length();
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < n; i++) {
            if(s.charAt(i) == '{' || s.charAt(i) == '[' || s.charAt(i) == '(') {
                st.push(s.charAt(i));
            }
            else {
                if(st.isEmpty()) return new String(Integer.toString(i));
                if(!st.isEmpty() && (st.peek() == '{' && s.charAt(i) == '}') || (st.peek() == '[' && s.charAt(i) == ']') || (st.peek() == '(' && s.charAt(i) == ')')) {
                    st.pop();
                }
                else {
                    return new String(Integer.toString(i));
                }
            }
        }
        return new String("Valid");
    }

    static void main() {
        String s = new String("([{])");
        System.out.println(solution(s));
    }
}
