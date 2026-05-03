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
        if (lists == null || lists.length == 0){
            return null;
        }
        PriorityQueue<ListNode> pq = new PriorityQueue<ListNode>(
            new Comparator<ListNode>(){
                public int compare(ListNode u, ListNode v){
                    return Integer.compare(u.val, v.val);
                }
            }
        );

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        for(ListNode node: lists){
            if (node != null)
                pq.offer(node);
        }

        while (!pq.isEmpty()){
            ListNode curr = pq.poll();
            tail.next = curr;
            tail = curr;
            if (curr.next != null){
                pq.offer(curr.next);
            }
        }
        return dummy.next;
    }
}