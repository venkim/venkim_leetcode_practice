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
    public ListNode sortList(ListNode head) {
        ListNode slow = head, fast = head;
        if (head == null || head.next == null) 
            return head;
        
        ListNode prev = null;
        while (fast != null && fast.next != null){
            fast = fast.next.next;
            prev = slow;
            slow = slow.next;
        }
        prev.next = null;
        ListNode list1 = sortList(head);
        ListNode list2 = sortList(slow);
        return merge(list1, list2);
    }
    private ListNode merge(ListNode u, ListNode v){
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while (u != null && v != null){
            if (u.val < v.val){
                tail.next = u;
                u = u.next;
            } else {
                tail.next = v;
                v = v.next;
            }
            tail = tail.next;
        }
        if (u != null){
            tail.next = u;
        }
        if (v != null){
            tail.next = v;
        }
        return dummy.next;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna