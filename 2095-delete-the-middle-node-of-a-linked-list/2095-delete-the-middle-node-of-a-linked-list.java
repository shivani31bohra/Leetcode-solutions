/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteMiddle(ListNode head) {
        // Edge case: single node (n = 1), middle is index 0 -> return null
        if (head == null || head.next == null) {
            return null;
        }

        ListNode prev = null; // Node just before the middle node
        ListNode slow = head; // Moves 1 step at a time
        ListNode fast = head; // Moves 2 steps at a time

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Unlink the middle node (slow)
        prev.next = slow.next;
        return head;
    }
}