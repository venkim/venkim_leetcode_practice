# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def mergeKLists(self, lists: list[ListNode | None]) -> ListNode | None:
        if not lists:
            return None
        n = len(lists)
        return self.mergeSort(lists, 0, n-1)

    def mergeSort(self, lists: list[ListNode | None], lo: int, hi : int) -> ListNode | None:
        if lo >= hi:
            return lists[lo]
        mid = lo + (hi - lo)//2
        l1 = self.mergeSort(lists, lo, mid)
        l2 = self.mergeSort(lists, mid + 1, hi)
        return self.merge(l1, l2)
    def merge(self, u:ListNoode, v:ListNode) -> ListNode | None:
        dummy = ListNode(-1)
        tail = dummy

        while u and v:
            if u.val < v.val:
                tail.next = u
                tail = tail.next
                u = u.next
            else:
                tail.next = v
                tail = tail.next
                v = v.next
        if u:
            tail.next = u
        if v:
            tail.next = v
        return dummy.next


        
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna