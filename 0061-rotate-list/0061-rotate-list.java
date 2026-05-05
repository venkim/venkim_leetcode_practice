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
        if (head == null || head.next == null || k == 0)
            return head;
        int n = getLength(head);

        k = k % n;
        if (k == 0) return head;
        ListNode slow = head;
        ListNode fast = head;
        while (k > 0){
            fast = fast.next;
            k -= 1;
        }
        while (fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }

        ListNode nhead = slow.next;
        slow.next = null;

        ListNode curr = nhead;
        while (curr.next != null){
            curr = curr.next;
        }
        curr.next = head;
        return nhead;
    }
    private int getLength(ListNode head){
        int rslt = 0;
        ListNode curr = head;
        while (curr != null){
            rslt += 1;
            curr = curr.next;
        }
        return rslt;
    }
}