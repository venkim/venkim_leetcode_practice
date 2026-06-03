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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || k == 0) return head;
        int len = getLength(head);
        if (len == 1) return head;
        k = k % len;
        if (k == 0) return head;
        ListNode slow = head, fast = head;
        int count = 0;
        while (count < k){
            fast = fast.next;
            count += 1;
        }
        while (fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }
        ListNode nhead = slow.next;
        slow.next = null;
        fast.next = head;

        return nhead;
    }
    private int getLength(ListNode h){
        ListNode curr = h;
        int len = 0;
        while (curr != null){
            curr = curr.next;
            len += 1;
        }
        return len;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna