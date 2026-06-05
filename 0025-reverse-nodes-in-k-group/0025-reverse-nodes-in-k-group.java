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
        ListNode curr = head, ktail = null, nhead = null;
        while (curr != null){
            int count = 0;
            while (curr != null && count < k){
                count += 1;
                curr = curr.next;
            }
            if (count == k){
                ListNode revhead = revknode(head, k);
                if (nhead == null)
                    nhead = revhead;
                if (ktail != null)
                    ktail.next = revhead;
                
                ktail = head;
                head = curr;
            }
        }
        if (ktail != null){
            ktail.next = head;
        }
        if (nhead == null)
            return head;
        return nhead;
        
    }
    private ListNode revknode(ListNode p, int k){
        ListNode curr = p, nhead = null;
        while (k > 0){
            ListNode sav = curr.next;
            curr.next = nhead;
            nhead = curr;
            curr = sav;
            k--;
        }
        return nhead;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna