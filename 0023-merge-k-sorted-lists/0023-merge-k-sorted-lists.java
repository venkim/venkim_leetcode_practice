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
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0)
            return null;
        
        int interval = 1, n = lists.length;
        while (interval < n){
            for(int i = 0; i < n - interval; i += 2*interval){
                lists[i] = mergeLists(lists[i], lists[i+interval]);
            }
            interval = interval * 2;
        }
        return lists[0];
    }
    private ListNode mergeLists(ListNode u, ListNode v){
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        while (u != null && v != null){
            if (u.val < v.val){
                tail.next = u;
                tail = u;
                u = u.next;
            } else {
                tail.next = v;
                tail = v;
                v = v.next;
            }
        }
        if (u != null)
            tail.next = u;
        if (v != null)
            tail.next = v;
        return dummy.next;
    }
}