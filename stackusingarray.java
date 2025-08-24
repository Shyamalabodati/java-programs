public class stackusingarrray {
    private int[] stack;
    private int top;
    private int size;

    // Constructor
    public MyStack(int size) {
        this.size = size;
        stack = new int[size];
        top = -1;
    }

    // push(x)
    public void push(int x) {
        if (top == size - 1) {
            System.out.println("Stack Overflow! Cannot push " + x);
        } else {
            stack[++top] = x;
        }
    }

    // pop()
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop.");
            return -1;
        } else {
            return stack[top--];
        }
    }

    // peek()
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        } else {
            return stack[top];
        }
    }

    // isEmpty()
    public boolean isEmpty() {
        return top == -1;
    }

    // display()
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.print("Stack: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }

    // Main method to test
    public static void main(String[] args) {
        MyStack s = new MyStack(5);

        s.push(5);
        s.push(10);
        s.push(15);
        s.display();

        System.out.println("Top element: " + s.peek());

        System.out.println("Popped: " + s.pop());
        s.display();
    }
}
