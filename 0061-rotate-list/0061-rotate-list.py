# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        if not head:
            return None
        if not head.next:
            return head;
        
        n = self.getLength(head)
        k = k % n
        if k == 0:
            return head
        fast = head
        count = 0
        while count < k:
            count += 1
            fast = fast.next
        
        slow = head
        while fast.next != None:
            fast = fast.next
            slow = slow.next
        
        nhead = slow.next
        slow.next = None
        fast.next = head

        return nhead
    
    def getLength(self, head: Optional[ListNode]):
        rslt = 0
        curr = head;
        while curr != None:
            rslt += 1
            curr = curr.next
        return rslt
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna