# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findDistance(self, root: TreeNode | None, p: int, q: int) -> int:
        lca = self.findlca(root, p, q)
        pdist = self.getdepth(lca, p)
        qdist = self.getdepth(lca, q)
        return pdist + qdist
    def findlca(self, curr:TreeNode, p:int, q:int) -> TreeNode:
        if curr is None:
            return curr
        if curr.val == p or curr.val == q:
            return curr
        lft = self.findlca(curr.left,  p, q)
        rgt = self.findlca(curr.right, p, q)
        if lft and rgt:
            return curr
        elif lft:
            return lft
        else:
            return rgt
    def getdepth(self, curr:TreeNode, target:int, curdep = 0)-> int:
        if curr is None:
            return -1
        if curr.val == target:
            return curdep
        lftdep = self.getdepth(curr.left,  target, 1 + curdep)
        rgtdep = self.getdepth(curr.right, target, 1 + curdep)
        return max(lftdep, rgtdep)
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna