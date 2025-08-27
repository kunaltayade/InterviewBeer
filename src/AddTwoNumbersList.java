// Definition for singly-linked list
class ListNode {
    int val;
    ListNodePQ next;

    ListNode(int val) {
        this.val = val;
    }
}

public class AddTwoNumbersList {

    public ListNodePQ addTwoNumbers(ListNodePQ l1, ListNodePQ l2) {
        ListNodePQ dummyHead = new ListNodePQ(0); // placeholder
        ListNodePQ current = dummyHead;

        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int num1 = 0;
            int num2 = 0;

            if (l1 != null) {
                num1 = l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                num2 = l2.val;
                l2 = l2.next;
            }

            int sum = num1 + num2 + carry;
            carry = sum / 10;
            int digit = sum % 10;

            current.next = new ListNodePQ(digit);
            current = current.next;
        }

        return dummyHead.next;
    }

    // Helper to print the list
    public void printList(ListNodePQ head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" → ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        AddTwoNumbersList solver = new AddTwoNumbersList();

        // Example: 342 + 465 = 807 → [2 → 4 → 3] + [5 → 6 → 4]
        ListNodePQ l1 = new ListNodePQ(2);
        l1.next = new ListNodePQ(4);
        l1.next.next = new ListNodePQ(3);

        ListNodePQ l2 = new ListNodePQ(5);
        l2.next = new ListNodePQ(6);
        l2.next.next = new ListNodePQ(4);

        ListNodePQ result = solver.addTwoNumbers(l1, l2);

        System.out.print("Result: ");
        solver.printList(result); // Output: 7 → 0 → 8
    }
}
