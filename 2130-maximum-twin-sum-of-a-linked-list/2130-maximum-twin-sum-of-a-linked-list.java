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
    public int pairSum(ListNode head) {
        Map<Integer,Integer> posmap = new HashMap<>();
        int n = 0;
        ListNode curr = head;
        int idx = 0;
        while (curr != null){
            posmap.put(idx++, curr.val);
            curr = curr.next;
        }       
        n = idx;

        int rslt = posmap.get(0) + posmap.get(n-1);
        for(int i = 0; i <= n/2 - 1; i++){
            rslt = Math.max(posmap.get(i) + posmap.get(n-1-i), rslt);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna