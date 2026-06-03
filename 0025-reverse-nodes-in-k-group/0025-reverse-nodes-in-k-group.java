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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode curr = head;
        ListNode nhead = null, ktail = null;
        while (curr != null){
            int count = 0;
            curr = head;
            while (curr != null && count < k){
                count += 1;
                curr = curr.next;
            }
            if (k == count){
                ListNode revhead = revk(head, k);
                if (nhead == null){
                    nhead = revhead;
                }
                if (ktail != null){
                    ktail.next = revhead;
                }
                ktail = head;
                head = curr;
            }
        }
        if (ktail != null) ktail.next = head;
        if (nhead == null) return head;
        return nhead;
        
    }
    private ListNode revk(ListNode head, int k){
        ListNode curr = head, nhead = null;
        while (k > 0){
            ListNode save = curr.next;
            curr.next = nhead;
            nhead = curr;
            curr = save;
            k--;
        }
        return nhead;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna