import java.util.ArrayDeque;

public class MinStack {
    private final ArrayDeque<Integer> stack = new ArrayDeque<>();
    private final ArrayDeque<Integer> minStack = new ArrayDeque<>();

    public void push(int val) {
        // 1. push val to stack
        // 2. currentMin = minStack empty ? val : Math.min(val, minStack.peek())
        // 3. push currentMin to minStack
    }

    public void pop() {
        // if stack.isEmpty() throw new IllegalStateException("Stack is empty");
        // pop from BOTH stack and minStack
    }

    public int top() {
        // if stack.isEmpty() throw new IllegalStateException("Stack is empty");
        // return stack.peek();
    }

    public int getMin() {
        // if minStack.isEmpty() throw new IllegalStateException("Stack is empty");
        // return minStack.peek();
    }

    public static void main(String[] args) {
        MinStack ms = new MinStack();
        ms.push(-2);
        ms.push(0);
        ms.push(-3);
        System.out.println("min1 -> " + ms.getMin());
        ms.pop();
        System.out.println("top -> " + ms.top());
        System.out.println("min2 -> " + ms.getMin());
        ms.pop();
        ms.pop();
        try {
            System.out.println("empty -> " + ms.getMin());
        } catch (IllegalStateException e) {
            System.out.println("empty -> caught: " + e.getMessage());
        }
    }
}