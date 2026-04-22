# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        rslt = []
        if not root:
            return rslt
        q = deque()
        q.append(root)
        lvl = 0
        while q:
            sz = len(q)
            rslt.append([])
            for i in range(sz):
                curr = q.popleft()
                rslt[lvl].append(curr.val)
                if curr.left:
                    q.append(curr.left)
                if curr.right:
                    q.append(curr.right)
            lvl += 1
        return rslt 
        