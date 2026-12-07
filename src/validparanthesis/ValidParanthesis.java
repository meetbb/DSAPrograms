package validparanthesis;

import java.util.HashMap;
import java.util.Stack;

public class ValidParanthesis {
    public boolean isValid(String s) {

        HashMap<Character, Character> mappedBrackets = new HashMap<>();
        mappedBrackets.put(')', '(');
        mappedBrackets.put('}', '{');
        mappedBrackets.put(']', '[');

        Stack<Character> mStack = new Stack<>();

        // Full string: s = "{{([])}()"
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i); // 0 = {

            if (!mappedBrackets.containsKey(c)) {
                mStack.push(c);
            } else {
                if (mStack.isEmpty()) {
                    return false;
                }
                char topElement = mStack.pop();
                if (topElement != mappedBrackets.get(c)) {
                    return false;
                }
            }
        }

        return mStack.isEmpty();
    }
}
