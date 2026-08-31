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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        if (head == null || head.next == null || head.next.next == null){
            return new int[]{-1, -1};
        }
        List<Integer> cps = new ArrayList<>();

        int mindis = Integer.MAX_VALUE, maxdis = Integer.MIN_VALUE;
        ListNode curr = head;
        int prevval = curr.val;
        curr = curr.next;
        int idx = 2;
        while (curr.next != null){
            int curval = curr.val;
            int nxtval = curr.next.val;
            if (curval > prevval && curval > nxtval){
                cps.add(idx);
            }
            if (curval < prevval && curval < nxtval){
                cps.add(idx);
            }
            
            idx += 1;
            prevval = curval;
            curr = curr.next;

            if (cps.size() > 1){
                int sz = cps.size();
                mindis = Math.min(mindis, cps.get(sz-1) - cps.get(sz-2) );
            }
        }
        if (cps.size() > 1){
            int sz = cps.size();
            maxdis = cps.get(sz - 1) - cps.get(0);
            return new int[]{mindis, maxdis};
        } else {
            return new int[]{-1,-1};
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna