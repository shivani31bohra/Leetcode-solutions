class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null) {
            return null;
        }

        ListNode dummy = new ListNode(0, head);
        ListNode l = dummy;
        ListNode curr = head;
        for (int i = 0; i < left - 1; i++) {
            l = l.next;
            curr = curr.next;
        }

        ListNode prev = null;
        ListNode next;
        ListNode subtail = curr;
        for (int i = 0; i < right - left + 1; i++) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        l.next = prev;
        subtail.next = curr;
        return dummy.next;
    }
}