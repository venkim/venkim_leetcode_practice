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
        ListNode curr = head;
        int idx = 0;
        while (curr != null){
            posmap.put(idx, curr.val);
            idx += 1;
            curr = curr.next;
        }
        int n = idx;
        int rslt = posmap.get(0) + posmap.get(n-1);
        for(int i = 1; i < n/2; i++){
            rslt = Math.max(rslt, posmap.get(i) + posmap.get(n-1-i));
        }
        return rslt;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna