import java.util.Stack;

class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st1 = new Stack<>();
        Stack<Character> st2 = new Stack<>();

        // Process string s into st1
        for (char c : s.toCharArray()) {
            if (c == '#') {
                if (!st1.isEmpty()) {
                    st1.pop();
                }
            } else {
                st1.push(c);
            }
        }

        // Process string t into st2
        for (char c : t.toCharArray()) {
            if (c == '#') {
                if (!st2.isEmpty()) {
                    st2.pop();
                }
            } else {
                st2.push(c);
            }
        }

        // Stack extends Vector, so equals() checks size and bottom-to-top order
        return st1.equals(st2);
    }
}