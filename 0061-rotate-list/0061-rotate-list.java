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
        if (head == null) return head;
        int n = getLength(head);
        k = k % n;
        if (k == 0) return head;
        // fast is ahead of slow by k
        ListNode slow = head, fast = head;
        while (fast != null && k > 1){
            fast = fast.next;
            k -= 1;
        }
        ListNode prev = null;
        while (fast.next != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next;
        }
        prev.next = null;
        fast.next = head;
        return slow;
    }
    private int getLength(ListNode curr){
        int rslt = 0;
        while (curr != null){
            rslt += 1;
            curr = curr.next;
        }
        return rslt;
    }
}