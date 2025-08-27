import java.util.Comparator;
import java.util.PriorityQueue;

class ListNodePQ {
    int val;
    ListNodePQ next;
    ListNodePQ(int v) { this.val = v; }
}

public class MergeKListsOldStyle {

    public static ListNodePQ mergeKLists(ListNodePQ[] lists) {
        if (lists == null || lists.length == 0) return null;

        // Create a PriorityQueue with custom Comparator (old-style)
        PriorityQueue<ListNodePQ> pq = new PriorityQueue<ListNodePQ>(lists.length, new Comparator<ListNodePQ>() {
            public int compare(ListNodePQ a, ListNodePQ b) {
                return a.val - b.val; // ascending order
            }
        });

        // Add first node of each list to PQ
        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null) {
                pq.offer(lists[i]);
            }
        }

        ListNodePQ dummy = new ListNodePQ(0);
        ListNodePQ cureent = dummy;

        // Extract min and push next node
        while (!pq.isEmpty()) {
            ListNodePQ smallest = pq.poll();
            cureent.next = smallest;
            cureent = cureent.next;

            if (smallest.next != null) {
                pq.offer(smallest.next);
            }
        }

        cureent.next = null; // end of merged list
        return dummy.next;
    }

    public static void main(String[] args) {
        // Example input
        ListNodePQ a = new ListNodePQ(1);
        a.next = new ListNodePQ(4);
        a.next.next = new ListNodePQ(5);

        ListNodePQ b = new ListNodePQ(1);
        b.next = new ListNodePQ(3);
        b.next.next = new ListNodePQ(4);

        ListNodePQ c = new ListNodePQ(2);
        c.next = new ListNodePQ(6);

        ListNodePQ[] lists = {a, b, c};

        ListNodePQ result = mergeKLists(lists);

        // Print merged list
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
        // Output: 1 1 2 3 4 4 5 6
    }
}
