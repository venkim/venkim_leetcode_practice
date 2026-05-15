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
    public ListNode oddEvenList(ListNode head) {

        ListNode oddxDummyHead = new ListNode(-1);
        ListNode evenDummyHead = new ListNode(-1);

        ListNode oddTail = oddxDummyHead;
        ListNode eveTail = evenDummyHead;

        ListNode savNext = null, savNextNext = null;
        ListNode curr = head;
        while (curr != null){
            System.out.println("curr val is "  + curr.val);
            savNext = curr.next;
            savNextNext = null;
            if (savNext != null && savNext.next != null){
                savNextNext = savNext.next;
            }

            oddTail.next = curr;
            oddTail = oddTail.next;

            if (curr.next != null){
                eveTail.next = savNext;
                savNext.next = null;
                eveTail = eveTail.next;
            } 
            curr = savNextNext;
        }
        
        oddTail.next = evenDummyHead.next;
        return oddxDummyHead.next;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna