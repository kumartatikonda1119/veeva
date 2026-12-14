package JavaTest;

import java.util.Stack;

public class ValidParenthesisII {
    public static boolean solution(String s) {
        int n  = s.length();
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < n; i++) {
            if(s.charAt(i) == '{' || s.charAt(i) == '[' || s.charAt(i) == '(') {
                st.push(s.charAt(i));
            }
            else {
                if(st.isEmpty()) return false;
                if(!st.isEmpty() && (st.peek() == '{' && s.charAt(i) == '}') || (st.peek() == '[' && s.charAt(i) == ']') || (st.peek() == '(' && s.charAt(i) == ')')) {
                    st.pop();
                }
                else {
                     return false;
                }
            }
        }
        return true;
    }
    public static int MaxNestingDepth(String s) {
        int ans = 0;
        if(solution(s)) {
            int n = s.length();
            int cnt = 0;
            for(int i = 0; i < n; i++) {
                if(s.charAt(i) == '{' || s.charAt(i) == '[' || s.charAt(i) == '(') {
                    cnt++;
                }
                else {
                    cnt = 0;
                }
                ans = Math.max(cnt, ans);
            }
        }
        return ans;
    }
    static void main() {
        String s = new String("([{}])");
        System.out.println(MaxNestingDepth(s));
    }
}
