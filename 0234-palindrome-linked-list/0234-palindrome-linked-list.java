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
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null){
            return true;
        }

        ListNode fsthalfend = getfirsthalfEnd(head);
        ListNode scdhalfsta = reverse(fsthalfend.next);

        ListNode p1 = head, p2 = scdhalfsta;
        while (p2 != null){
            if (p2.val != p1.val)
                return false;
            p1 = p1.next;
            p2 = p2.next;
        }
        return true;
    }
    private ListNode getfirsthalfEnd(ListNode head){
        ListNode curr = head, slow = head, fast = head;
        while (fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    private ListNode reverse(ListNode head){
        ListNode curr = head, nhead = null;
        while (curr != null){
            ListNode savcurr = curr.next;
            curr.next = nhead;
            nhead = curr;
            curr = savcurr;
        }
        return nhead;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna