# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def splitBST(self, root: TreeNode | None, target: int) -> list[TreeNode | None]:
        if not root:
            return [None, None]

        if root.val > target:
            lft = self.splitBST(root.left, target)
            root.left = lft[1]
            return [lft[0], root]
        #otherwise, recursively split right subtree
        else:
            rgt = self.splitBST(root.right, target)
            root.right = rgt[0]
            return [root, rgt[1]]



# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna