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
        ListNode slow = head, fast = head;
       
        int n = getLength(head);
        //System.out.println(" n = " + n + " k = " + k);
        k = k % n;
        if (k == 0 || n == 1){
            return head;
        }
        //System.out.println(" n = " + n + " k = " + k);
        while (k > 0 && fast != null){
            k -= 1;
            fast = fast.next;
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

    private int getLength(ListNode t){
        ListNode curr = t;
        int rslt = 0;
        while (curr != null){
            curr = curr.next;
            rslt += 1;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna