public import java.util.Stack;

public class ParenthesesBalance {
    
    // Function to check if the parentheses are balanced
    public static boolean isBalanced(String expression) {
        // Create a stack to store opening brackets
        Stack<Character> stack = new Stack<>();
        
        // Traverse through each character in the expression
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            
            // If the character is an opening bracket, push it onto the stack
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            }
            // If the character is a closing bracket, check for matching opening bracket
            else if (ch == ')' || ch == ']' || ch == '}') {
                // Check if the stack is empty or the top of the stack doesn't match the closing bracket
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') || (ch == ']' && top != '[') || (ch == '}' && top != '{')) {
                    return false;
                }
            }
        }
        
        // If the stack is empty, the expression is balanced
        return stack.isEmpty();
    }
    
    public static void main(String[] args) {
        String expression = "{[()()]}";  // Test input
        
        if (isBalanced(expression)) {
            System.out.println("The expression is balanced.");
        } else {
            System.out.println("The expression is not balanced.");
        }
    }
}
 {
    
}
