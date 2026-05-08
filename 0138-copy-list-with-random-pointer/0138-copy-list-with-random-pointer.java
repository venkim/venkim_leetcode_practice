/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return head;

        Node curr = head;
        while (curr != null){
            Node tsav = curr.next;  //save for later
            // curr next is the dup  and make it point to original next noe
            curr.next = new Node(curr.val);
            curr.next.next = tsav;

            curr = tsav;
        }

        curr = head;
        while (curr != null){
            Node tsav = curr.next.next;
            if (curr.random != null){
                // set the random for the dup node
                curr.next.random = curr.random.next;
            }
            curr = tsav;
        }

        // Now separate it out
        Node nhead = new Node(-1);
        Node tail = nhead;

        curr = head;
        while (curr != null){
            Node tsave = curr.next.next;

            tail.next = curr.next;
            tail = tail.next;
            curr.next = tsave;
            
            curr = tsave;
        }
        return nhead.next;
    }
}