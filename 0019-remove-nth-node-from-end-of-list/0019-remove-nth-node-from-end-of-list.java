class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode ptr1 = dummy;
        ListNode ptr2 = dummy;

        // Create a gap of n + 1 steps so ptr1 stops right before the target node
        for (int i = 0; i <= n; i++) {
            ptr2 = ptr2.next;
        }

        // Shift both pointers together until ptr2 reaches the end
        while (ptr2 != null) {
            ptr1 = ptr1.next;
            ptr2 = ptr2.next;
        }

        // Remove the nth node from the end
        ptr1.next = ptr1.next.next;

        return dummy.next;
    }
}