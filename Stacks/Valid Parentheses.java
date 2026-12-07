import java.util.HashMap;
import java.util.Stack;
class Solution {
    public boolean isValid(String exp) {
        Stack<Character> s = new Stack<>();
        HashMap<Character, Character> pairs = new HashMap<>();
        pairs.put(')', '(');
        pairs.put('}', '{');
        pairs.put(']', '[');
        for (char ch : exp.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                s.push(ch);
            }
            else if (ch == ')' || ch == ']' || ch == '}') {
                if (s.isEmpty() || s.peek() != pairs.get(ch)) {
                    return false;
                }
                s.pop();
            }
        }
        return s.isEmpty();
    }
}