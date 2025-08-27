import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingTwoStacks<E> {

    private final Deque<E> stack1 = new ArrayDeque<>();
    private final Deque<E> stack2 = new ArrayDeque<>();

    // Add to the back of the queue
    public void enque(E value) {
        stack1.push(value);
    }

    // Remove from the front of the queue (null if empty)
    public E deque() {
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        if (stack2.isEmpty()) {
            return null;
        }
        return stack2.pop();
    }
}
