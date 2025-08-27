import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class TopKLargestVerbose {

    /**
     * Returns the K largest numbers from the input array.
     *
     * Approach:
     * - Maintain a MIN-HEAP (PriorityQueue with natural order) of size at most K.
     * - Iterate all numbers:
     *     * If heap has < K elements, push the number.
     *     * Else compare the number with the smallest in the heap (peek()):
     *         - If number is larger, pop the smallest and push the new number.
     *         - Otherwise ignore it.
     * - At the end, the heap holds the K largest numbers (in no particular order).
     * - Extract and sort descending for a nice output.
     *
     * Time Complexity: O(n log k) — each offer/poll on a heap of size K.
     * Space Complexity: O(k) — heap stores at most K elements.
     */
    public static List<Integer> topKLargest(int[] nums, int k) {
        // Output list to return; start empty by default.
        List<Integer> result = new ArrayList<>();

        // Guard conditions: empty input or non-positive k → no work.
        if (nums == null || nums.length == 0) {
            return result; // []
        }
        if (k <= 0) {
            return result; // []
        }

        // If k is larger than the number of elements, we only need at most nums.length results.
        // This clamp keeps the heap bounded and avoids unnecessary work.
        if (k > nums.length) {
            k = nums.length;
        }

        // Java PriorityQueue is a min-heap by default (natural ordering).
        // We keep only the K largest elements in this min-heap.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);

        // Process each number in the input array.
        for (int i = 0; i < nums.length; i++) {
            int value = nums[i];

            // If we have not yet collected K elements, just push.
            if (minHeap.size() < k) {
                minHeap.offer(value);
                } else {
                    // If the new value is larger than the smallest kept so far,
                    // we should replace that smallest with this new, bigger value.
                    if (value > minHeap.peek()) {
                        minHeap.poll();      // remove current smallest among the kept K
                        minHeap.offer(value); // insert the new candidate
                    }
                    // Else: ignore this value since it's not in the top K.
                }
            }
        

        // The heap now contains K largest numbers in no particular order.
        // Extract them into the result list.
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll());
        }

        // Optional but nice: sort descending so the largest appears first.
        Collections.sort(result, Collections.reverseOrder());

        return result;
    }

    // Small demo
    public static void main(String[] args) {
        int[] nums = {7, 1, 9, 3, 12, 4, 8};
        int k = 3;

        List<Integer> topK = topKLargest(nums, k);
        System.out.println("Top " + k + " largest: " + topK); // e.g., [12, 9, 8]
    }
}
