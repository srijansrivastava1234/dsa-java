
import java.util.ArrayDeque;

public class MinStackBlind {

    private ArrayDeque<Integer> stack = new ArrayDeque<>();
    private ArrayDeque<Integer> minStack = new ArrayDeque<>();

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(val, minStack.peek()));
        }
    }

    public void pop() {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Stack is Empty");
        } else {
            stack.pop();
            minStack.pop();
        }
    }

    public int top() {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Stack is Empty");
        } else {
            return stack.peek();
        }
    }

    public int getMin() {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Stack is Empty");
        } else {
            return minStack.peek();
        }
    }

    public static void main(String[] args) {
        MinStackBlind ms = new MinStackBlind();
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
        } catch (IllegalArgumentException e) {
            System.out.println("empty -> caught: " + e.getMessage());
        }
    }
}
