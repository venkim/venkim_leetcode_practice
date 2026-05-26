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

        Node nhead = new Node(-1);
        Node ntail = nhead;
        curr = head;
        while (curr != null){
            Node savNext = curr.next.next;

            ntail.next = curr.next;
            ntail = ntail.next;
            
            curr.next = savNext;
            curr = savNext;
        }
        return nhead.next;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna