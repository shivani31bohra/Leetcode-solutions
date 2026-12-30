
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = new ListNode(0);
ListNode ptr = result;
int carry = 0;

while (l1 != null || l2 != null) {
    int sum = 0 + carry;
    if (l1 != null) {
        sum = sum + l1.val;
        l1 = l1.next;
    }
    if (l2 != null) {
        sum = sum + l2.val;
        l2 = l2.next;
    }
    carry = sum / 10;
    sum = sum % 10;

    ptr.next = new ListNode(sum);
    ptr = ptr.next;
}

// Agar loop ke baad bhi carry bacha ho (e.g., 5 + 5)
if (carry > 0) {
    ptr.next = new ListNode(carry);
}

return result.next;
    }
}