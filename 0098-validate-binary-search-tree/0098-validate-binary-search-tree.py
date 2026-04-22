# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isValidBST(self, root: Optional[TreeNode]) -> bool:
        stk = []
        prev = -math.inf
        curr = root
        while curr or stk:
            # populate stack
            while curr is not None:
                stk.append(curr)
                curr = curr.left
            # pop the stk - to get curr
            curr = stk.pop()
            if curr.val <= prev:
                return False
            # populate prev for next
            prev = curr.val
            curr = curr.right
        return True

        