package Stack;
import java.util.*;


public class question2 {

    // This is the leetcode question number 20 in which we have to check whether the string is valid or not.

    public static boolean valid_parenthesis(String str){
        Stack<Character> stack = new Stack<>();
        for (char ch : str.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            else{
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (ch == ')' && top != '(') {
                    return false;
                }
                if (ch == ']' && top != '[') {
                    return false;
                }
                if (ch == '}' && top != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String str = "[({})]";
        System.out.println(valid_parenthesis(str));
    }
}
