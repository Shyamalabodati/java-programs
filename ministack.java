import java.util.Stack;

public class MiniStack {
    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    public MiniStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public int pop() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        int val = stack.pop();
        if (val == minStack.peek()) {
            minStack.pop();
        }
        return val;
    }

    public int top() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack.peek();
    }

    public int getMin() {
        if (minStack.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return minStack.peek();
    }

    public static void main(String[] args) {
        MiniStack miniStack = new MiniStack();
        miniStack.push(10);
        miniStack.push(5);
        miniStack.push(8);
        System.out.println("Current Min: " + miniStack.getMin()); // 5
        miniStack.pop();
        System.out.println("Top: " + miniStack.top());           // 5
        System.out.println("Current Min: " + miniStack.getMin()); // 5
        miniStack.pop();
        System.out.println("Current Min: " + miniStack.getMin()); // 10
    }
}

