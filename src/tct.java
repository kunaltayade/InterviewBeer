
import java.util.Stack;

/**
 * A stack that supports push, pop, and getMin() in O(1) time.
 */
class SpecialStack extends Stack<Integer> {
    private final Stack<Integer> min = new Stack<>();

    /**
     * Pushes an element onto the stack and updates the min stack.
     */
    @Override
    public Integer push(Integer x) {
        super.push(x);

        if (min.isEmpty() || x <= min.peek()) {
            min.push(x);
        }
        return x;
    }

    /**
     * Pops the top element and updates the min stack accordingly.
     */
    @Override
    public Integer pop() {
        int popped = super.pop();
        if (popped == min.peek()) {
            min.pop();
        }
        return popped;
    }

    /**
     * Returns the minimum element in the stack.
     */
    public int getMin() {
        if (min.isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return min.peek();
    }

    public static void main(String[] args) {
        try {
            SpecialStack s = new SpecialStack();
            s.push(10);
            s.push(20);
            s.push(30);
            System.out.println("Min: " + s.getMin()); // 10
            s.push(5);
            System.out.println("Min: " + s.getMin()); // 5
            s.pop();
            System.out.println("Min after pop: " + s.getMin()); // 10
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
