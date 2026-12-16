# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    LFTB = '('
    RGTB = ')'
    def __init__(self):
        self.lft = 0

    def str2tree(self, s: str) -> Optional[TreeNode]:
        n = len(s)
        if self.lft == n:
            return None
        rgt = self.lft
        while rgt < n and s[rgt] != self.LFTB and s[rgt] != self.RGTB:
            rgt += 1
        root = TreeNode( int(s[self.lft:rgt]) )
        
        self.lft = rgt
        if self.lft < n and s[self.lft] == self.LFTB:
            self.lft += 1
            root.left = self.str2tree(s)
            self.lft += 1  # skip that rgt bracket
        if self.lft < n and s[self.lft] == self.LFTB:
            self.lft += 1
            root.right = self.str2tree(s)
            self.lft += 1  # skip right bracket
        return root
        


        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna