# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findDistance(self, root: TreeNode | None, p: int, q: int) -> int:
        lca = self.findlca(root, p, q)
        return self.finddist(lca, p) + self.finddist(lca, q)

    def finddist(self, curr: TreeNode, target: int, currdep=0) -> int:
        if not curr:
            return -1
        if curr.val == target:
            return currdep
        lftdist = self.finddist(curr.left,  target, currdep + 1)
        rgtdist = self.finddist(curr.right, target, currdep + 1)
        return max(lftdist, rgtdist)

    def findlca(self, curr: TreeNode| None, p: int, q: int)->TreeNode:
        if (not curr):
            return None
        if curr.val == p or curr.val == q:
            return curr
        lft = self.findlca(curr.left, p, q)
        rgt = self.findlca(curr.right, p, q)
        
        if lft and rgt:
            return curr
        elif lft:
            return lft
        else:
            return rgt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna