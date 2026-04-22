# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
from collections import deque
class Solution:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        rslt = []
        if not root:
            return rslt
        lvl = 0
        q = deque()
        q.append(root)
   
        while q:
            rslt.append([])
            sz = len(q)
            for i in range(sz):
                curr = q.popleft()
                rslt[lvl].append(curr.val)

                if curr.left:
                    q.append(curr.left)
                if curr.right:
                    q.append(curr.right)
            # next level
            lvl += 1
        return rslt


        